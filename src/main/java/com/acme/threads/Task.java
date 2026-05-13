package com.acme.threads;

/**
 * @author josel.rojas
 *
 */
public class Task {

	private int id;
	private String name;
	private String numClient;
	private String state;
	private String processedBy;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNumClient() {
		return numClient;
	}

	public void setNumClient(String numClient) {
		this.numClient = numClient;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getProcessedBy() {
		return processedBy;
	}

	public void setProcessedBy(String processedBy) {
		this.processedBy = processedBy;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Task [id=");
		builder.append(id);
		builder.append(", name=");
		builder.append(name);
		builder.append(", numClient=");
		builder.append(numClient);
		builder.append(", state=");
		builder.append(state);
		builder.append(", processedBy=");
		builder.append(processedBy);
		builder.append("]");
		return builder.toString();
	}

}
