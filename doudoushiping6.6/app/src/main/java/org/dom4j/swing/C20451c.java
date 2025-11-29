package org.dom4j.swing;

import java.util.Enumeration;
import javax.swing.tree.TreeNode;
import org.dom4j.AbstractC20441m;

/* renamed from: org.dom4j.swing.c */
/* loaded from: classes.dex */
public class C20451c implements TreeNode {

    /* renamed from: b */
    protected static final Enumeration<? extends TreeNode> f62997b = new Enumeration() { // from class: org.dom4j.swing.c.1
        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return false;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return null;
        }
    };

    /* renamed from: a */
    private TreeNode f62998a;

    /* renamed from: c */
    protected AbstractC20441m f62999c;

    /* renamed from: a */
    public int mo6135a(TreeNode treeNode) {
        return -1;
    }

    /* renamed from: a */
    public TreeNode mo6136a(int i) {
        return null;
    }

    /* renamed from: b */
    public boolean mo6133b() {
        return false;
    }

    /* renamed from: c */
    public int mo6132c() {
        return 0;
    }

    /* renamed from: d */
    public boolean mo6131d() {
        return true;
    }

    public C20451c() {
    }

    public C20451c(AbstractC20441m mVar) {
        this.f62999c = mVar;
    }

    public C20451c(TreeNode treeNode, AbstractC20441m mVar) {
        this.f62998a = treeNode;
        this.f62999c = mVar;
    }

    /* renamed from: a */
    public Enumeration<? extends TreeNode> mo6137a() {
        return f62997b;
    }

    /* renamed from: h */
    public TreeNode m6130h() {
        return this.f62998a;
    }

    public String toString() {
        String text = this.f62999c.getText();
        return text != null ? text.trim() : "";
    }

    /* renamed from: a */
    public void m6134a(C20451c cVar) {
        this.f62998a = cVar;
    }

    /* renamed from: i */
    public AbstractC20441m m6129i() {
        return this.f62999c;
    }
}
