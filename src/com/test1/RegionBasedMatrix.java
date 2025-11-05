package com.test1;

public class RegionBasedMatrix {
	private long providerId;
	private String providerCode;
	private String name;
	private String regionName;
	private String orgUnit;
	private String domain;
	private String subDomain;
	private String boxName;
	private String docHoldStatus;

	public RegionBasedMatrix() {

	}

	public RegionBasedMatrix(long providerId, String providerCode, String name, String regionName, String orgUnit,
			String domain, String subDomain, String boxName, String docHoldStatus) {
		super();
		this.providerId = providerId;
		this.providerCode = providerCode;
		this.name = name;
		this.regionName = regionName;
		this.orgUnit = orgUnit;
		this.domain = domain;
		this.subDomain = subDomain;
		this.boxName = boxName;
		this.docHoldStatus = docHoldStatus;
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

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public String getOrgUnit() {
		return orgUnit;
	}

	public void setOrgUnit(String orgUnit) {
		this.orgUnit = orgUnit;
	}

	public String getDomain() {
		return domain;
	}

	public void setDomain(String domain) {
		this.domain = domain;
	}

	public String getSubDomain() {
		return subDomain;
	}

	public void setSubDomain(String subDomain) {
		this.subDomain = subDomain;
	}

	public String getBoxName() {
		return boxName;
	}

	public void setBoxName(String boxName) {
		this.boxName = boxName;
	}

	public String getDocHoldStatus() {
		return docHoldStatus;
	}

	public void setDocHoldStatus(String docHoldStatus) {
		this.docHoldStatus = docHoldStatus;
	}

}
