package com.test1;

public class TraceabilityMatrixProvider {
	private long providerId;
	private String providerCode;
	private String name;
	private boolean traceAvailable;
	private boolean piiDataAvailable;
	private String accessSheet;
	private String traceId;
	private String firewallMainfest;
	private String cloudFront;
	private String speedyRoute;
	private boolean isAvailable;

	public TraceabilityMatrixProvider() {

	}

	public TraceabilityMatrixProvider(long providerId, String providerCode, String name, boolean traceAvailable,
			boolean piiDataAvailable, String accessSheet, String traceId, String firewallMainfest, String cloudFront,
			String speedyRoute, boolean isAvailable) {
		super();
		this.providerId = providerId;
		this.providerCode = providerCode;
		this.name = name;
		this.traceAvailable = traceAvailable;
		this.piiDataAvailable = piiDataAvailable;
		this.accessSheet = accessSheet;
		this.traceId = traceId;
		this.firewallMainfest = firewallMainfest;
		this.cloudFront = cloudFront;
		this.speedyRoute = speedyRoute;
		this.isAvailable = isAvailable;
	}

	public long getProviderId() {
		return providerId;
	}

	public void setProviderId(long providerId) {
		this.providerId = providerId;
	}

	public String getProviderCode() {
		return providerCode;
	}

	public void setProviderCode(String providerCode) {
		this.providerCode = providerCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isTraceAvailable() {
		return traceAvailable;
	}

	public void setTraceAvailable(boolean traceAvailable) {
		this.traceAvailable = traceAvailable;
	}

	public boolean isPiiDataAvailable() {
		return piiDataAvailable;
	}

	public void setPiiDataAvailable(boolean piiDataAvailable) {
		this.piiDataAvailable = piiDataAvailable;
	}

	public String getAccessSheet() {
		return accessSheet;
	}

	public void setAccessSheet(String accessSheet) {
		this.accessSheet = accessSheet;
	}

	public String getTraceId() {
		return traceId;
	}

	public void setTraceId(String traceId) {
		this.traceId = traceId;
	}

	public String getFirewallMainfest() {
		return firewallMainfest;
	}

	public void setFirewallMainfest(String firewallMainfest) {
		this.firewallMainfest = firewallMainfest;
	}

	public String getCloudFront() {
		return cloudFront;
	}

	public void setCloudFront(String cloudFront) {
		this.cloudFront = cloudFront;
	}

	public String getSpeedyRoute() {
		return speedyRoute;
	}

	public void setSpeedyRoute(String speedyRoute) {
		this.speedyRoute = speedyRoute;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

}
