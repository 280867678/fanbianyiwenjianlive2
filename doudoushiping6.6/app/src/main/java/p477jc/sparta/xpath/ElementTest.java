package p477jc.sparta.xpath;

import p477jc.sparta.Sparta;

/* renamed from: jc.sparta.xpath.ElementTest */
/* loaded from: classes.dex */
public class ElementTest extends NodeTest {
    private final String tagName_;

    @Override // p477jc.sparta.xpath.NodeTest
    public boolean isStringValue() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ElementTest(String str) {
        this.tagName_ = Sparta.intern(str);
    }

    @Override // p477jc.sparta.xpath.NodeTest
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public String getTagName() {
        return this.tagName_;
    }

    public String toString() {
        return this.tagName_;
    }
}
