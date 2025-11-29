package defpackage;

import com.mcxtzhang.indexlib.suspension.a;

/* compiled from: BaseIndexBean.java */
/* renamed from: qh  reason: default package */
/* loaded from: classes.dex */
public abstract class qh implements a {
    private String baseIndexTag;

    public String getBaseIndexTag() {
        return this.baseIndexTag;
    }

    @Override // com.mcxtzhang.indexlib.suspension.a
    public String getSuspensionTag() {
        return this.baseIndexTag;
    }

    @Override // com.mcxtzhang.indexlib.suspension.a
    public boolean isShowSuspension() {
        return true;
    }

    public qh setBaseIndexTag(String str) {
        this.baseIndexTag = str;
        return this;
    }
}
