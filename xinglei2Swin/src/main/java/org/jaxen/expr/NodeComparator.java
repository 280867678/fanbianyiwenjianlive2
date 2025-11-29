package org.jaxen.expr;

import java.util.Comparator;
import org.jaxen.Navigator;
import org.jaxen.UnsupportedAxisException;

class NodeComparator implements Comparator {
    private Navigator navigator;

    NodeComparator(Navigator navigator) {
        this.navigator = navigator;
    }

    public int compare(java.lang.Object r8, java.lang.Object r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = r7.navigator;
        r1 = 0;
        if (r0 != 0) goto L_0x0006;
    L_0x0005:
        return r1;
    L_0x0006:
        r0 = r7.isNonChild(r8);
        r2 = 1;
        r3 = -1;
        if (r0 == 0) goto L_0x004a;
    L_0x000e:
        r0 = r7.isNonChild(r9);
        if (r0 == 0) goto L_0x004a;
    L_0x0014:
        r0 = r7.navigator;	 Catch:{ UnsupportedAxisException -> 0x0049 }
        r0 = r0.getParentNode(r8);	 Catch:{ UnsupportedAxisException -> 0x0049 }
        r4 = r7.navigator;	 Catch:{ UnsupportedAxisException -> 0x0049 }
        r4 = r4.getParentNode(r9);	 Catch:{ UnsupportedAxisException -> 0x0049 }
        if (r0 != r4) goto L_0x0044;	 Catch:{ UnsupportedAxisException -> 0x0049 }
    L_0x0022:
        r5 = r7.navigator;	 Catch:{ UnsupportedAxisException -> 0x0049 }
        r5 = r5.isNamespace(r8);	 Catch:{ UnsupportedAxisException -> 0x0049 }
        if (r5 == 0) goto L_0x0033;	 Catch:{ UnsupportedAxisException -> 0x0049 }
    L_0x002a:
        r5 = r7.navigator;	 Catch:{ UnsupportedAxisException -> 0x0049 }
        r5 = r5.isAttribute(r9);	 Catch:{ UnsupportedAxisException -> 0x0049 }
        if (r5 == 0) goto L_0x0033;	 Catch:{ UnsupportedAxisException -> 0x0049 }
    L_0x0032:
        return r3;	 Catch:{ UnsupportedAxisException -> 0x0049 }
    L_0x0033:
        r3 = r7.navigator;	 Catch:{ UnsupportedAxisException -> 0x0049 }
        r9 = r3.isNamespace(r9);	 Catch:{ UnsupportedAxisException -> 0x0049 }
        if (r9 == 0) goto L_0x0044;	 Catch:{ UnsupportedAxisException -> 0x0049 }
    L_0x003b:
        r9 = r7.navigator;	 Catch:{ UnsupportedAxisException -> 0x0049 }
        r8 = r9.isAttribute(r8);	 Catch:{ UnsupportedAxisException -> 0x0049 }
        if (r8 == 0) goto L_0x0044;	 Catch:{ UnsupportedAxisException -> 0x0049 }
    L_0x0043:
        return r2;	 Catch:{ UnsupportedAxisException -> 0x0049 }
    L_0x0044:
        r8 = r7.compare(r0, r4);	 Catch:{ UnsupportedAxisException -> 0x0049 }
        return r8;
    L_0x0049:
        return r1;
    L_0x004a:
        r0 = r7.getDepth(r8);	 Catch:{ UnsupportedAxisException -> 0x0085 }
        r4 = r7.getDepth(r9);	 Catch:{ UnsupportedAxisException -> 0x0085 }
        r5 = r8;	 Catch:{ UnsupportedAxisException -> 0x0085 }
    L_0x0053:
        if (r0 <= r4) goto L_0x005e;	 Catch:{ UnsupportedAxisException -> 0x0085 }
    L_0x0055:
        r6 = r7.navigator;	 Catch:{ UnsupportedAxisException -> 0x0085 }
        r5 = r6.getParentNode(r5);	 Catch:{ UnsupportedAxisException -> 0x0085 }
        r0 = r0 + -1;	 Catch:{ UnsupportedAxisException -> 0x0085 }
        goto L_0x0053;	 Catch:{ UnsupportedAxisException -> 0x0085 }
    L_0x005e:
        if (r5 != r9) goto L_0x0061;	 Catch:{ UnsupportedAxisException -> 0x0085 }
    L_0x0060:
        return r2;	 Catch:{ UnsupportedAxisException -> 0x0085 }
    L_0x0061:
        if (r4 <= r0) goto L_0x006c;	 Catch:{ UnsupportedAxisException -> 0x0085 }
    L_0x0063:
        r2 = r7.navigator;	 Catch:{ UnsupportedAxisException -> 0x0085 }
        r9 = r2.getParentNode(r9);	 Catch:{ UnsupportedAxisException -> 0x0085 }
        r4 = r4 + -1;	 Catch:{ UnsupportedAxisException -> 0x0085 }
        goto L_0x0061;	 Catch:{ UnsupportedAxisException -> 0x0085 }
    L_0x006c:
        if (r9 != r8) goto L_0x006f;	 Catch:{ UnsupportedAxisException -> 0x0085 }
    L_0x006e:
        return r3;	 Catch:{ UnsupportedAxisException -> 0x0085 }
    L_0x006f:
        r8 = r7.navigator;	 Catch:{ UnsupportedAxisException -> 0x0085 }
        r8 = r8.getParentNode(r5);	 Catch:{ UnsupportedAxisException -> 0x0085 }
        r0 = r7.navigator;	 Catch:{ UnsupportedAxisException -> 0x0085 }
        r0 = r0.getParentNode(r9);	 Catch:{ UnsupportedAxisException -> 0x0085 }
        if (r8 != r0) goto L_0x0082;	 Catch:{ UnsupportedAxisException -> 0x0085 }
    L_0x007d:
        r8 = r7.compareSiblings(r5, r9);	 Catch:{ UnsupportedAxisException -> 0x0085 }
        return r8;
    L_0x0082:
        r5 = r8;
        r9 = r0;
        goto L_0x006f;
    L_0x0085:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.expr.NodeComparator.compare(java.lang.Object, java.lang.Object):int");
    }

    private boolean isNonChild(Object obj) {
        if (!this.navigator.isAttribute(obj)) {
            if (this.navigator.isNamespace(obj) == null) {
                return null;
            }
        }
        return true;
    }

    private int compareSiblings(Object obj, Object obj2) throws UnsupportedAxisException {
        obj = this.navigator.getFollowingSiblingAxisIterator(obj);
        while (obj.hasNext()) {
            if (obj.next().equals(obj2)) {
                return -1;
            }
        }
        return 1;
    }

    private int getDepth(Object obj) throws UnsupportedAxisException {
        int i = 0;
        while (true) {
            obj = this.navigator.getParentNode(obj);
            if (obj == null) {
                return i;
            }
            i++;
        }
    }
}
