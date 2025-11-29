package p477jc.sparta.xpath;

/* renamed from: jc.sparta.xpath.AttrExpr */
/* loaded from: classes.dex */
public abstract class AttrExpr extends BooleanExpr {
    private final String attrName_;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AttrExpr(String str) {
        this.attrName_ = str;
    }

    public String getAttrName() {
        return this.attrName_;
    }

    public String toString() {
        return "@" + this.attrName_;
    }
}
