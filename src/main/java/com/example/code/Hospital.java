package com.example.code;

public class Hospital {
	int Patient_id;
	String Patient_name;
	String doj;
	String slot;
	public Hospital() {}
	public Hospital(int Patient_id,String name,String doj,String slot) 
	{
		super();
		this.Patient_id=Patient_id;
		Patient_name=name;
		this.doj=doj;
		this.slot=slot;
	}
	public int getPatient_id() {
		return Patient_id;
	}
	public void setPatient_id(int patient_id) {
		Patient_id = patient_id;
	}
	public String getPatient_name() {
		return Patient_name;
	}
	public void setPatient_name(String patient_name) {
		Patient_name = patient_name;
	}
	public String getDoj() {
		return doj;
	}
	public void setDoj(String doj) {
		this.doj = doj;
	}
	public String getSlot() {
		return slot;
	}
	public void setSlot(String slot) {
		this.slot = slot;
	}
	
}
