package org.dom4j.swing;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import javax.swing.tree.TreeNode;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20384d;
import org.dom4j.AbstractC20441m;

/* renamed from: org.dom4j.swing.a */
/* loaded from: classes.dex */
public class C20448a extends C20451c {

    /* renamed from: a */
    protected List<TreeNode> f62993a;

    @Override // org.dom4j.swing.C20451c
    /* renamed from: b */
    public boolean mo6133b() {
        return true;
    }

    public C20448a() {
    }

    public C20448a(AbstractC20368b bVar) {
        super(bVar);
    }

    public C20448a(TreeNode treeNode, AbstractC20368b bVar) {
        super(treeNode, bVar);
    }

    @Override // org.dom4j.swing.C20451c
    /* renamed from: a */
    public Enumeration<TreeNode> mo6137a() {
        return new Enumeration<TreeNode>() { // from class: org.dom4j.swing.a.1

            /* renamed from: b */
            private int f62995b = -1;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f62995b + 1 < C20448a.this.mo6132c();
            }

            /* renamed from: a */
            public TreeNode nextElement() {
                C20448a aVar = C20448a.this;
                int i = this.f62995b + 1;
                this.f62995b = i;
                return aVar.mo6136a(i);
            }
        };
    }

    @Override // org.dom4j.swing.C20451c
    /* renamed from: a */
    public TreeNode mo6136a(int i) {
        return m6143e().get(i);
    }

    @Override // org.dom4j.swing.C20451c
    /* renamed from: c */
    public int mo6132c() {
        return m6143e().size();
    }

    @Override // org.dom4j.swing.C20451c
    /* renamed from: a */
    public int mo6135a(TreeNode treeNode) {
        return m6143e().indexOf(treeNode);
    }

    @Override // org.dom4j.swing.C20451c
    /* renamed from: d */
    public boolean mo6131d() {
        return m6141g().nodeCount() <= 0;
    }

    @Override // org.dom4j.swing.C20451c
    public String toString() {
        return this.f62999c.getName();
    }

    /* renamed from: e */
    protected List<TreeNode> m6143e() {
        if (this.f62993a == null) {
            this.f62993a = m6142f();
        }
        return this.f62993a;
    }

    /* renamed from: f */
    protected List<TreeNode> m6142f() {
        String text;
        AbstractC20368b g = m6141g();
        int nodeCount = g.nodeCount();
        ArrayList arrayList = new ArrayList(nodeCount);
        for (int i = 0; i < nodeCount; i++) {
            AbstractC20441m node = g.node(i);
            if (!(node instanceof AbstractC20384d) || ((text = node.getText()) != null && text.trim().length() > 0)) {
                arrayList.add(m6144a(node));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    protected TreeNode m6144a(AbstractC20441m mVar) {
        if (mVar instanceof AbstractC20368b) {
            return new C20448a(this, (AbstractC20368b) mVar);
        }
        return new C20451c(this, mVar);
    }

    /* renamed from: g */
    protected AbstractC20368b m6141g() {
        return (AbstractC20368b) this.f62999c;
    }
}
