package org.jsoup.select;

import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.jsoup.nodes.Element;
import org.jsoup.p588a.C21201c;

/* renamed from: org.jsoup.select.b */
/* loaded from: classes.dex */
abstract class AbstractC21360b extends AbstractC21363c {

    /* renamed from: a */
    final ArrayList<AbstractC21363c> f66126a;

    /* renamed from: b */
    int f66127b;

    AbstractC21360b() {
        this.f66127b = 0;
        this.f66126a = new ArrayList<>();
    }

    AbstractC21360b(Collection<AbstractC21363c> collection) {
        this();
        this.f66126a.addAll(collection);
        m1681b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC21363c m1683a() {
        int i = this.f66127b;
        if (i > 0) {
            return this.f66126a.get(i - 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1682a(AbstractC21363c cVar) {
        this.f66126a.set(this.f66127b - 1, cVar);
    }

    /* renamed from: b */
    void m1681b() {
        this.f66127b = this.f66126a.size();
    }

    /* renamed from: org.jsoup.select.b$a */
    /* loaded from: classes.dex */
    static final class C21361a extends AbstractC21360b {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C21361a(Collection<AbstractC21363c> collection) {
            super(collection);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21361a(AbstractC21363c... cVarArr) {
            this(Arrays.asList(cVarArr));
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            for (int i = 0; i < this.f66127b; i++) {
                if (!this.f66126a.get(i).mo1651a(element, element2)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return C21201c.m2520a(this.f66126a, ConstantUtils.PLACEHOLDER_STR_ONE);
        }
    }

    /* renamed from: org.jsoup.select.b$b */
    /* loaded from: classes.dex */
    static final class C21362b extends AbstractC21360b {
        C21362b(Collection<AbstractC21363c> collection) {
            if (this.f66127b > 1) {
                this.f66126a.add(new C21361a(collection));
            } else {
                this.f66126a.addAll(collection);
            }
            m1681b();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21362b(AbstractC21363c... cVarArr) {
            this(Arrays.asList(cVarArr));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21362b() {
        }

        /* renamed from: b */
        public void m1680b(AbstractC21363c cVar) {
            this.f66126a.add(cVar);
            m1681b();
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            for (int i = 0; i < this.f66127b; i++) {
                if (this.f66126a.get(i).mo1651a(element, element2)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return C21201c.m2520a(this.f66126a, ", ");
        }
    }
}
