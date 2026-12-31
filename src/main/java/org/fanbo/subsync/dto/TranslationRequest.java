package org.fanbo.subsync.dto;

public class TranslationRequest {

    private String q;
    private String source;
    private String target;

    public String getQ(){
        return q;
    }
    public String getSource(){
        return source;
    }
    public String getTarget(){
        return target;
    }

    public void setQ(String qInput){
        q = qInput;
    }
    public void setTarget(String targetInput){
        target = targetInput;
    }

    public void getSource(String sourceInput){
        source = sourceInput;
    }




}
