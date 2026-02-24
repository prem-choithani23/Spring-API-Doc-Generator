package com.prem_choithani.extractor;

public class Block {

    String method;
    String endpoint;

    public String getFunction() {
        return function;
    }

    public void setFunction(String function) {
        this.function = function;
    }

    String function;

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    @Override
    public String toString() {
        return "Block{" +
                "method='" + method + '\'' +
                ", endpoint='" + endpoint + '\'' +
                ", methodName='" + function + '\'' +
                '}';
    }

    public Block() {
    }

    public Block(String method, String endpoint, String function) {
        this.method = method;
        this.endpoint = endpoint;
        this.function = function;
    }
}
