package service;

import java.util.List;
import java.util.Optional;

import entities.Worker;

public class WorkerService extends Worker{

	public boolean temId(List<Worker> list, int id) {
		
		for(Worker x : list) {
			if(x.getId() == id) {
				return true;
			}
		}
		return false;
	}
	
	public Optional<Worker> buscarPorId(List<Worker> list, int id){
		
		for(Worker x : list) {
			if(x.getId() == id) {
				return Optional.of(x);
			}
		}
		return Optional.empty();
	}
}
