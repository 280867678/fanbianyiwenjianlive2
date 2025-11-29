package defpackage;

/* compiled from: BaseIndexPinyinBean.java */
/* renamed from: rh  reason: default package */
/* loaded from: classes.dex */
public abstract class rh extends qh {
    private String baseIndexPinyin;

    public String getBaseIndexPinyin() {
        return this.baseIndexPinyin;
    }

    public abstract String getTarget();

    public boolean isNeedToPinyin() {
        return true;
    }

    public rh setBaseIndexPinyin(String str) {
        this.baseIndexPinyin = str;
        return this;
    }
}
