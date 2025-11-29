package cn.jpush.android.api;

import java.io.Serializable;
import java.util.Set;

/* loaded from: classes.dex */
public class JPushMessage implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a */
    private String f6543a;

    /* renamed from: b */
    private Set<String> f6544b;

    /* renamed from: c */
    private String f6545c;

    /* renamed from: d */
    private int f6546d;

    /* renamed from: e */
    private boolean f6547e;

    /* renamed from: f */
    private boolean f6548f;

    /* renamed from: g */
    private int f6549g;

    /* renamed from: h */
    private String f6550h;

    public String getAlias() {
        return this.f6543a;
    }

    public String getCheckTag() {
        return this.f6545c;
    }

    public int getErrorCode() {
        return this.f6546d;
    }

    public String getMobileNumber() {
        return this.f6550h;
    }

    public int getSequence() {
        return this.f6549g;
    }

    public boolean getTagCheckStateResult() {
        return this.f6547e;
    }

    public Set<String> getTags() {
        return this.f6544b;
    }

    public boolean isTagCheckOperator() {
        return this.f6548f;
    }

    public void setAlias(String str) {
        this.f6543a = str;
    }

    public void setCheckTag(String str) {
        this.f6545c = str;
    }

    public void setErrorCode(int i) {
        this.f6546d = i;
    }

    public void setMobileNumber(String str) {
        this.f6550h = str;
    }

    public void setSequence(int i) {
        this.f6549g = i;
    }

    public void setTagCheckOperator(boolean z) {
        this.f6548f = z;
    }

    public void setTagCheckStateResult(boolean z) {
        this.f6547e = z;
    }

    public void setTags(Set<String> set) {
        this.f6544b = set;
    }

    public String toString() {
        return "JPushMessage{alias='" + this.f6543a + "', tags=" + this.f6544b + ", checkTag='" + this.f6545c + "', errorCode=" + this.f6546d + ", tagCheckStateResult=" + this.f6547e + ", isTagCheckOperator=" + this.f6548f + ", sequence=" + this.f6549g + ", mobileNumber=" + this.f6550h + '}';
    }
}
