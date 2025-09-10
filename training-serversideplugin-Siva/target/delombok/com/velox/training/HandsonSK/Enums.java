package com.velox.training.HandsonSK;

public class Enums {
    public enum SampleStatus {
        RECEIVED("Received"),
        UNDER_REVIEW("Under Review");

        private final String status;

        SampleStatus(String status) {
            this.status = status;
        }

        public String getStatus() {
            return status;
        }
    }
}