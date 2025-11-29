package com.tencent.cos.xml.model.tag.eventstreaming;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class JSONInput implements Serializable {
    public String type;

    public JSONInput(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public JSONInput withType(String str) {
        setType(str);
        return this;
    }

    public void setType(JSONType jSONType) {
        setType(jSONType == null ? null : jSONType.toString());
    }

    public JSONInput withType(JSONType jSONType) {
        setType(jSONType);
        return this;
    }

    public JSONInput(JSONType jSONType) {
        this.type = jSONType.toString();
    }
}
