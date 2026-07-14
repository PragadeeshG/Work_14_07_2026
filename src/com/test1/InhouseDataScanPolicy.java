package com.test1;

public class InhouseDataScanPolicy {
	private long scanPolicyId;
	private String policyName;
	private String policyCategory;
	private String scanEngine;
	private String targetDataSource;
	private String scanPattern;
	private String classificationRule;
	private String scheduleFrequency;
	private String notificationEnabled;
	private String autoRemediationEnabled;
	private String createdBy;
	private String createdDate;
	private String initiatedBy;
	private String lastExecutionTime;

	public InhouseDataScanPolicy() {

	}

	public InhouseDataScanPolicy(long scanPolicyId, String policyName, String policyCategory, String scanEngine,
			String targetDataSource, String scanPattern, String classificationRule, String scheduleFrequency,
			String notificationEnabled, String autoRemediationEnabled, String createdBy, String createdDate,
			String initiatedBy, String lastExecutionTime) {
		super();
		this.scanPolicyId = scanPolicyId;
		this.policyName = policyName;
		this.policyCategory = policyCategory;
		this.scanEngine = scanEngine;
		this.targetDataSource = targetDataSource;
		this.scanPattern = scanPattern;
		this.classificationRule = classificationRule;
		this.scheduleFrequency = scheduleFrequency;
		this.notificationEnabled = notificationEnabled;
		this.autoRemediationEnabled = autoRemediationEnabled;
		this.createdBy = createdBy;
		this.createdDate = createdDate;
		this.initiatedBy = initiatedBy;
		this.lastExecutionTime = lastExecutionTime;
	}

	public long getScanPolicyId() {
		return scanPolicyId;
	}

	public void setScanPolicyId(long scanPolicyId) {
		this.scanPolicyId = scanPolicyId;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public String getPolicyCategory() {
		return policyCategory;
	}

	public void setPolicyCategory(String policyCategory) {
		this.policyCategory = policyCategory;
	}

	public String getScanEngine() {
		return scanEngine;
	}

	public void setScanEngine(String scanEngine) {
		this.scanEngine = scanEngine;
	}

	public String getTargetDataSource() {
		return targetDataSource;
	}

	public void setTargetDataSource(String targetDataSource) {
		this.targetDataSource = targetDataSource;
	}

	public String getScanPattern() {
		return scanPattern;
	}

	public void setScanPattern(String scanPattern) {
		this.scanPattern = scanPattern;
	}

	public String getClassificationRule() {
		return classificationRule;
	}

	public void setClassificationRule(String classificationRule) {
		this.classificationRule = classificationRule;
	}

	public String getScheduleFrequency() {
		return scheduleFrequency;
	}

	public void setScheduleFrequency(String scheduleFrequency) {
		this.scheduleFrequency = scheduleFrequency;
	}

	public String getNotificationEnabled() {
		return notificationEnabled;
	}

	public void setNotificationEnabled(String notificationEnabled) {
		this.notificationEnabled = notificationEnabled;
	}

	public String getAutoRemediationEnabled() {
		return autoRemediationEnabled;
	}

	public void setAutoRemediationEnabled(String autoRemediationEnabled) {
		this.autoRemediationEnabled = autoRemediationEnabled;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(String initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public String getLastExecutionTime() {
		return lastExecutionTime;
	}

	public void setLastExecutionTime(String lastExecutionTime) {
		this.lastExecutionTime = lastExecutionTime;
	}

}
