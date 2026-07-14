package com.test1;

public class InhouseDataScanResult {
	private long scanResultId;
	private long scanJobId;
	private String assetId;
	private long totalFilesScanned;
	private long totalRecordsScanned;
	private long sensitiveRecordsDetected;
	private long policyViolations;
	private long scanDurationSeconds;
	private String highestRiskLevel;
	private String scanSummary;
	private String resultLocation;
	private String generatedBy;
	private String generatedDate;
	private String reviewedDate;
	private String status;

	public InhouseDataScanResult() {

	}

	public InhouseDataScanResult(long scanResultId, long scanJobId, String assetId, long totalFilesScanned,
			long totalRecordsScanned, long sensitiveRecordsDetected, long policyViolations, long scanDurationSeconds,
			String highestRiskLevel, String scanSummary, String resultLocation, String generatedBy,
			String generatedDate, String reviewedDate, String status) {
		super();
		this.scanResultId = scanResultId;
		this.scanJobId = scanJobId;
		this.assetId = assetId;
		this.totalFilesScanned = totalFilesScanned;
		this.totalRecordsScanned = totalRecordsScanned;
		this.sensitiveRecordsDetected = sensitiveRecordsDetected;
		this.policyViolations = policyViolations;
		this.scanDurationSeconds = scanDurationSeconds;
		this.highestRiskLevel = highestRiskLevel;
		this.scanSummary = scanSummary;
		this.resultLocation = resultLocation;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.reviewedDate = reviewedDate;
		this.status = status;
	}

	public long getScanResultId() {
		return scanResultId;
	}

	public void setScanResultId(long scanResultId) {
		this.scanResultId = scanResultId;
	}

	public long getScanJobId() {
		return scanJobId;
	}

	public void setScanJobId(long scanJobId) {
		this.scanJobId = scanJobId;
	}

	public String getAssetId() {
		return assetId;
	}

	public void setAssetId(String assetId) {
		this.assetId = assetId;
	}

	public long getTotalFilesScanned() {
		return totalFilesScanned;
	}

	public void setTotalFilesScanned(long totalFilesScanned) {
		this.totalFilesScanned = totalFilesScanned;
	}

	public long getTotalRecordsScanned() {
		return totalRecordsScanned;
	}

	public void setTotalRecordsScanned(long totalRecordsScanned) {
		this.totalRecordsScanned = totalRecordsScanned;
	}

	public long getSensitiveRecordsDetected() {
		return sensitiveRecordsDetected;
	}

	public void setSensitiveRecordsDetected(long sensitiveRecordsDetected) {
		this.sensitiveRecordsDetected = sensitiveRecordsDetected;
	}

	public long getPolicyViolations() {
		return policyViolations;
	}

	public void setPolicyViolations(long policyViolations) {
		this.policyViolations = policyViolations;
	}

	public long getScanDurationSeconds() {
		return scanDurationSeconds;
	}

	public void setScanDurationSeconds(long scanDurationSeconds) {
		this.scanDurationSeconds = scanDurationSeconds;
	}

	public String getHighestRiskLevel() {
		return highestRiskLevel;
	}

	public void setHighestRiskLevel(String highestRiskLevel) {
		this.highestRiskLevel = highestRiskLevel;
	}

	public String getScanSummary() {
		return scanSummary;
	}

	public void setScanSummary(String scanSummary) {
		this.scanSummary = scanSummary;
	}

	public String getResultLocation() {
		return resultLocation;
	}

	public void setResultLocation(String resultLocation) {
		this.resultLocation = resultLocation;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(String generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getReviewedDate() {
		return reviewedDate;
	}

	public void setReviewedDate(String reviewedDate) {
		this.reviewedDate = reviewedDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
