package cd;

import android.animation.TypeEvaluator;
import android.support.p019v4.graphics.PathParser;

/* renamed from: cd.̖̗̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22542 implements TypeEvaluator<PathParser.PathDataNode[]> {

    /* renamed from: ̖̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    private PathParser.PathDataNode[] f68385;

    private C22542() {
    }

    C22542(PathParser.PathDataNode[] pathDataNodeArr) {
        this.f68385 = pathDataNodeArr;
    }

    /* renamed from: ̗ */
    public PathParser.PathDataNode[] evaluate(float f, PathParser.PathDataNode[] pathDataNodeArr, PathParser.PathDataNode[] pathDataNodeArr2) {
        if (PathParser.canMorph(pathDataNodeArr, pathDataNodeArr2)) {
            PathParser.PathDataNode[] pathDataNodeArr3 = this.f68385;
            if (pathDataNodeArr3 == null || !PathParser.canMorph(pathDataNodeArr3, pathDataNodeArr)) {
                this.f68385 = PathParser.deepCopyNodes(pathDataNodeArr);
            }
            for (int i = 0; i < pathDataNodeArr.length; i++) {
                this.f68385[i].interpolatePathDataNode(pathDataNodeArr[i], pathDataNodeArr2[i], f);
            }
            return this.f68385;
        }
        throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
    }
}
