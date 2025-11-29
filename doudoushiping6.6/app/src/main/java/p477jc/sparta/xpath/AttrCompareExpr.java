package p477jc.sparta.xpath;

import p477jc.sparta.Sparta;

/* renamed from: jc.sparta.xpath.AttrCompareExpr */
/* loaded from: classes.dex */
public abstract class AttrCompareExpr extends AttrExpr {
    private final String attrValue_;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AttrCompareExpr(String str, String str2) {
        super(str);
        this.attrValue_ = Sparta.intern(str2);
    }

    public String getAttrValue() {
        return this.attrValue_;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String toString(String str) {
        return "[" + super.toString() + str + "'" + this.attrValue_ + "']";
    }
}
