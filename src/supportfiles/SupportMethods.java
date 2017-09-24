package supportfiles;


import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.border.BevelBorder;
import javax.swing.border.SoftBevelBorder;

import basicgui.*;
import vendingmachine.Shelf;
import vendingmachine.Slot;
import vendingmachine.VMList;
import vendingmachine.VendingMachine;
import handler.*;
import product.ProdArcList;
import product.ProductArchetype;

public final class SupportMethods {

	private static String username;
	private static Integer authorization;
	
	private SupportMethods() {
		
	}
	
	public static String vmDescription(final String vm) {
		return VMList.getMachine(VMList.getMachineIndex(vm)).getDescription();
	}
	
	public static String vmPosition(final String vm) {
		return  VMList.getMachine(VMList.getMachineIndex(vm)).getPosition();
	}
	
	public static VendingMachine getVM(final String vm) {
		return VMList.getMachine(VMList.getMachineIndex(vm));
	}
	
	public static MyPanel vmData(final VendingMachine vm, final String data){
		final MyPanel panel = new MyPanel(new BorderLayout());
		final JLabel lbl = new JLabel("", 0);
		switch (data) {
		case "Name":
			lbl.setText(vm.getVMName());
			break;
		case "Desc":
			lbl.setText(vm.getDescription());
			break;
		case "Pos":
			lbl.setText(vm.getPosition());
			break;
		default:
			lbl.setText("ERRORE");
			break;
		}
		panel.add(lbl);
		panel.setBorder(new SoftBevelBorder(BevelBorder.RAISED));
		return panel;
	}


	
	public static MyPanel dataPanel(final Boolean destroy, final Boolean manage, final Boolean manageOrBuy){
		final MyPanel vmlPanel = new MyPanel(null);
		vmlPanel.setLayout(new BoxLayout(vmlPanel, BoxLayout.Y_AXIS));
		for (final VendingMachine vm : VMList.list()) {
			final MyPanel vmPanel = new MyPanel(null);
			vmPanel.setLayout(new BoxLayout(vmPanel, BoxLayout.X_AXIS));
			vmPanel.add(SupportMethods.vmData(vm, "Name"));
			vmPanel.add(SupportMethods.vmData(vm, "Desc"));
			vmPanel.add(SupportMethods.vmData(vm, "Pos"));
			if (destroy) {
				final MyPanel btPanel = new MyPanel(new BorderLayout());
				final MyButton delete = new MyButton("Delete");
				deleteAction(delete, VMList.list().indexOf(vm), vmlPanel);
				btPanel.add(delete);
				vmPanel.add(btPanel);
			}
			if(manage) {
				final MyPanel btPanel = new MyPanel(new BorderLayout());
				final MyButton info = new MyButton(manageOrBuy ? "More inforamtion" : "Buy from VM");
				infoAction(info, VMList.list().indexOf(vm), vmlPanel, manageOrBuy);
				btPanel.add(info);
				vmPanel.add(btPanel);
			}
			vmlPanel.add(vmPanel);
		}
		return vmlPanel;
	}
	
	private static void deleteAction(final MyButton bt, final int index, final MyPanel panel){
		bt.addActionListener(e -> {
			final ActionListenerHandler alhandler = new ActionListenerHandler();
			final List<Object> obj = new ArrayList<>();
			obj.add((Integer) index);
			final JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(panel);
			obj.add(topFrame);
			alhandler.buttonHandler(CaseHandler.DESTROY, (ArrayList<?>) obj);
		});
	}

	private static void infoAction(final MyButton bt, final int index, final MyPanel panel, final Boolean manageOrBuy) {
		bt.addActionListener(e -> {
			final ActionListenerHandler actionHandlerListener = new ActionListenerHandler();
			final List<Object> obj = new ArrayList<>();
			final VendingMachine vm = VMList.getMachine(VMList.getMachineIndex(VMList.list().get(index).getVMName()));
			obj.add(vm.getVMName());
			obj.add(vm.getDescription());
			obj.add(vm.getPosition());
			actionHandlerListener.buttonHandler(manageOrBuy ? CaseHandler.VIEWVM : CaseHandler.BUYFROMVM, (ArrayList<?>) obj);
			obj.clear();
			obj.add((MyFrame) SwingUtilities.getWindowAncestor(panel));
			actionHandlerListener.buttonHandler(CaseHandler.CLOSETHIS, obj);
		});
	}
	
	public static String getUsername() {
		return SupportMethods.username;
	}

	public static void setUsername(final String username) {
		SupportMethods.username = username;
	}

	public static Integer getAuthorization() {
		return SupportMethods.authorization;
	}

	public static void setAuthorization(final Integer authorization) {
		SupportMethods.authorization = authorization;
	}
	
	public static List<Object> setGraphicPanleList(final int index, final String buttonTxt){
		final List<Object> objList = new ArrayList<>();
		final MyPanel panel0 = new MyPanel(null);
		panel0.setLayout(new BoxLayout(panel0, BoxLayout.X_AXIS));
		final MyPanel panel1 = new MyPanel(new BorderLayout());
		final MyPanel panel2 = new MyPanel(new BorderLayout());
		final JLabel lbl = new JLabel(VMList.getMachine(index).getVMName());
		objList.add(lbl);		
		panel1.add(lbl);
		final MyButton button = new MyButton(buttonTxt);
		objList.add(button);
		panel2.add(button);
		panel0.add(panel1);
		panel0.add(panel2);
		panel0.setBorder(new SoftBevelBorder(BevelBorder.RAISED));
		objList.add(panel0);
		return objList;
	}
	
	public static ProductArchetype getProd(final String vmName, final Integer shelfIndex, final Integer slotIndex) {
		return  VMList.getMachine(VMList.getMachineIndex(vmName)).getShelf(shelfIndex).getSlot(slotIndex).getProd();
	}
	
	public static List<ProductArchetype> getAllProdList(){
		return (List<ProductArchetype>) ProdArcList.getAllProd();	
	}
	
	public static List<ProductArchetype> getProdList(final Integer index){
		final List<Slot> slotList = getSlotsFromVMWithProdSupport(index);
		final List<ProductArchetype> prodList = new ArrayList<>();
		for (final Slot slot : slotList) {
				 prodList.add(slot.getProd());
		}
		return prodList;
	}
	
	public static List<Integer> getProdQtList(final Integer index){
		final List<Slot> slotList = getSlotsFromVMWithProdSupport(index);
		final List<Integer> prodQtList = new ArrayList<>();
		for (final Slot slot : slotList) {
				prodQtList.add(slot.getQt());
		}
		return prodQtList;
	}
	
	public static List<Slot> getSlotsFromVMWithProd(final Integer index){
		return getSlotsFromVMWithProdSupport(index);
	}
	
	private static List<Slot> getSlotsFromVMWithProdSupport(final Integer index){
		final List<Slot> slotList = getSlotFromVm(index);
		final List<Slot> slotWithProd = new ArrayList<>();
		for (final Slot slot : slotList) {
			if(slot.getQt() != null) {
				slotWithProd.add(slot);
			}
		}
		return slotWithProd;
	}
	
	public static Integer getVMIndex(final String vm) {
		return VMList.getMachineIndex(vm);
	}
	
	public static List<Shelf> getAllVMShelf(final String vm){
		return VMList.getMachine(VMList.getMachineIndex(vm)).getAllShelf();
	}
	
	private static List<Slot> getSlotFromVm(final Integer index){
		final VendingMachine vm = VMList.getMachine(index);
		final List<Shelf> shelfList = vm.getAllShelf();
		final List<Slot> slotList = new ArrayList<>();
		for (final Shelf shelf : shelfList) {
			slotList.addAll(shelf.getAllSlot());
		}
		return slotList;
	}
	
	public static List<Slot> getSlotFromShelf(final String vmIndex, final Integer shelfIndex){
		return VMList.getMachine(VMList.getMachineIndex(vmIndex)).getShelf(shelfIndex).getAllSlot();
	}
	
	public static Integer getQt(final String vmName, final Integer shelfIndex, final Integer slotIndex) {
		if(VMList.getMachine(VMList.getMachineIndex(vmName))
		.getShelf(shelfIndex).getSlot(slotIndex).getQt() != null) {
			return VMList.getMachine(VMList.getMachineIndex(vmName))
					.getShelf(shelfIndex).getSlot(slotIndex).getQt();
		}else {
			return 0;
		}
		
	}
	
	public static Float getCost(final String vmName, final Integer shelfIndex, final Integer slotIndex) {
		if(VMList.getMachine(VMList.getMachineIndex(vmName))
				.getShelf(shelfIndex).getSlot(slotIndex).getCost() != null) {
					return VMList.getMachine(VMList.getMachineIndex(vmName))
							.getShelf(shelfIndex).getSlot(slotIndex).getCost();
				}else {
					return (float) 0.0;
				}
	}
	
}
