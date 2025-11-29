package mirror.android.content.res;

import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefConstructor;
import mirror.RefMethod;

/* loaded from: classes.dex */
public class AssetManager {
    public static Class<?> TYPE = android.content.res.AssetManager.class;
    @MethodParams({String.class})
    public static RefMethod<Integer> addAssetPath;
    public static RefConstructor<android.content.res.AssetManager> ctor;

    static {
        RefClass.load(AssetManager.class, android.content.res.AssetManager.class);
    }
}
