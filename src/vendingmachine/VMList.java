package vendingmachine;

import java.util.ArrayList;
import java.util.List;

public final class VMList {

	private static List<VendingMachine> listVm = new ArrayList<>();
	private static VendingMachine tmpVM;
	
	private VMList() {
		
	}
	
	public static void addItem(final VendingMachine vm){
		listVm.add(vm);
	}
	
	public static void addItem(final VendingMachine vm, final int index){
		listVm.add(index, vm);
	}
	
	public static void removeItem(final int index){
		listVm.remove(index);
	}
	
	public static VendingMachine getMachine(final int index){
		return listVm.get(index);
	}
	
	public static Integer getMachineIndex(final String name) {
		for (final VendingMachine vendingMachine : listVm) {
			if(vendingMachine.getVMName().equals(name)) {
				return getMachineIndexSupport(vendingMachine);
			}
		}
		return null;
	}
	
	public static Integer getMachineIndex(final VendingMachine vm) {
		return getMachineIndexSupport(vm);
	}
	
	public static List<VendingMachine> list(){
		final List<VendingMachine> list = new ArrayList<>();
		if(!listVm.isEmpty()){
			list.addAll(listVm);
		}
		return list;
	}
	
	public static void clear(){
		listVm.clear();
	}
	
	public static void setTmpVM(final VendingMachine vm){
		tmpVM = vm;
	}
	
	public static VendingMachine getTmpVM(){
		return tmpVM;
	}
	
	private static Integer getMachineIndexSupport(final VendingMachine vm) {
		return listVm.indexOf(vm);
	}
	
}
