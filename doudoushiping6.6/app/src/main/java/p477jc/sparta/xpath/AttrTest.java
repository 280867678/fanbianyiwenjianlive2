package p477jc.sparta.xpath;

/* renamed from: jc.sparta.xpath.AttrTest */
/* loaded from: classes.dex */
public class AttrTest extends NodeTest {
    private final String attrName_;

    @Override // p477jc.sparta.xpath.NodeTest
    public boolean isStringValue() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AttrTest(String str) {
        this.attrName_ = str;
    }

    @Override // p477jc.sparta.xpath.NodeTest
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public String getAttrName() {
        return this.attrName_;
    }

    public String toString() {
        return "@" + this.attrName_;
    }
}
