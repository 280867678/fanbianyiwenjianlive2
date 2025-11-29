package cd;

import android.content.res.Resources;
import android.graphics.Path;
import android.support.p019v4.graphics.PathParser;
import android.util.Log;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22378 {
    int mChangingConfigurations;

    /* renamed from: ̖̖̗̖̗̖  reason: not valid java name and contains not printable characters */
    String f67950;

    /* renamed from: ̖̙̙̗̗̗  reason: not valid java name and contains not printable characters */
    protected PathParser.PathDataNode[] f67951;

    public void applyTheme(Resources.Theme theme) {
    }

    public boolean canApplyTheme() {
        return false;
    }

    /* renamed from: ̖̖̖̖̗ */
    public boolean mo72654() {
        return false;
    }

    public C22378() {
        this.f67951 = null;
    }

    /* renamed from: ̗̗̙̖  reason: not valid java name and contains not printable characters */
    public void m72685(int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + CryptoBox.decrypt("FCD68662871A2DBB");
        }
        Log.v(CryptoBox.decrypt("464C8FF393496E9CD0E64AAF535110950D4A41EDEBF14627"), str + CryptoBox.decrypt("7AF96E26B55A5B54431518F937FB90E4A5C43ED0EB0606C2") + this.f67950 + CryptoBox.decrypt("167DFEED127F903C025B8742A3AFD910") + m69593(this.f67951));
    }

    /* renamed from: ̗ */
    public String m69593(PathParser.PathDataNode[] pathDataNodeArr) {
        float[] fArr;
        String decrypt = CryptoBox.decrypt("9E98F6E3B41B05D2");
        int i = 0;
        while (i < pathDataNodeArr.length) {
            String str = decrypt + pathDataNodeArr[i].mType + CryptoBox.decrypt("20A8FE156CD69E38");
            for (int i2 = 0; i2 < pathDataNodeArr[i].mParams.length; i2++) {
                str = str + fArr[i2] + CryptoBox.decrypt("070250D9A74ACCE8");
            }
            i++;
            decrypt = str;
        }
        return decrypt;
    }

    public C22378(C22378 r2) {
        this.f67951 = null;
        this.f67950 = r2.f67950;
        this.mChangingConfigurations = r2.mChangingConfigurations;
        this.f67951 = PathParser.deepCopyNodes(r2.f67951);
    }

    /* renamed from: ̖ */
    public void m69594(Path path) {
        path.reset();
        PathParser.PathDataNode[] pathDataNodeArr = this.f67951;
        if (pathDataNodeArr != null) {
            PathParser.PathDataNode.nodesToPath(pathDataNodeArr, path);
        }
    }

    public String getPathName() {
        return this.f67950;
    }

    public PathParser.PathDataNode[] getPathData() {
        return this.f67951;
    }

    public void setPathData(PathParser.PathDataNode[] pathDataNodeArr) {
        if (!PathParser.canMorph(this.f67951, pathDataNodeArr)) {
            this.f67951 = PathParser.deepCopyNodes(pathDataNodeArr);
        } else {
            PathParser.updateNodes(this.f67951, pathDataNodeArr);
        }
    }
}
