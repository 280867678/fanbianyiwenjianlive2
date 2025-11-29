package cd;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.cloudinject.feature.ann.Dex2C;
import dalvik.system.DexClassLoader;
import java.io.File;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̖̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22322 {

    /* renamed from: ̖̖̖̗̗̙̖  reason: not valid java name and contains not printable characters */
    private ClassLoader f67898;

    /* renamed from: ̖̖̖̗̙̗̙  reason: not valid java name and contains not printable characters */
    private Context f67899;

    /* renamed from: ̖̙̙̗̙̖̙  reason: not valid java name and contains not printable characters */
    private File f67900;

    /* renamed from: ̙̖̖̗̖̙̗  reason: not valid java name and contains not printable characters */
    private Context f67901;

    /* renamed from: ̙̖̖̙̗̗̙  reason: not valid java name and contains not printable characters */
    private Resources f67902;

    /* renamed from: ̙̖̙̖̙̖̖  reason: not valid java name and contains not printable characters */
    private AssetManager f67903;

    /* renamed from: ̙̖̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    private File f67904;

    /* renamed from: ̙̖̙̙̙̙̖  reason: not valid java name and contains not printable characters */
    private C22350 f67905;

    /* renamed from: ̙̙̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    private String f67906;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22322(Context context, File file) throws Exception {
        this.f67904 = file;
        this.f67899 = context;
        this.f67900 = context.getDir(CryptoBox.decrypt("477578BC5424458F"), 0);
        try {
            this.f67906 = C23015.m68696(context, file.getAbsolutePath());
            this.f67898 = m69659(context, file, this.f67900, context.getClassLoader());
            this.f67903 = m69658(this.f67904);
            this.f67902 = m69660(context, this.f67903);
            this.f67901 = new C22329(this);
            this.f67905 = new C22350(this);
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(CryptoBox.decrypt("71BF65DF8979788932577F7C7117A487"), e);
        }
    }

    /* renamed from: ̗ */
    protected ClassLoader m69659(Context context, File file, File file2, ClassLoader classLoader) throws Exception {
        return new DexClassLoader(file.getAbsolutePath(), context.getFilesDir().getAbsolutePath(), file2.getAbsolutePath(), classLoader);
    }

    /* renamed from: ̙̗ */
    protected AssetManager m69658(File file) throws Exception {
        AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
        C22349.m72631(assetManager).mo69644(CryptoBox.decrypt("B53F56A769DFFC7F8814561E1B8C92D0"), String.class).call(file.getAbsolutePath());
        return assetManager;
    }

    /* renamed from: ̗ */
    protected Resources m69660(Context context, AssetManager assetManager) throws Exception {
        return new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
    }

    /* renamed from: ̗̗̗̗̖̙  reason: not valid java name and contains not printable characters */
    public File m72609() {
        return this.f67904;
    }

    /* renamed from: ̗̗̗̗̖̗  reason: not valid java name and contains not printable characters */
    public Context m72608() {
        return this.f67899;
    }

    /* renamed from: ̗̗̗̖̗̖  reason: not valid java name and contains not printable characters */
    public Context m72606() {
        return this.f67901;
    }

    /* renamed from: ̗̗̗̗̖̖  reason: not valid java name and contains not printable characters */
    public AssetManager m72607() {
        return this.f67902.getAssets();
    }

    /* renamed from: ̗̗̗̗̙̖  reason: not valid java name and contains not printable characters */
    public Resources m72613() {
        return this.f67902;
    }

    /* renamed from: ̗̗̗̗̗̙  reason: not valid java name and contains not printable characters */
    public ClassLoader m72612() {
        return this.f67898;
    }

    /* renamed from: ̗̗̗̗̗̗  reason: not valid java name and contains not printable characters */
    public File m72611() {
        return this.f67900;
    }

    /* renamed from: ̗̗̗̗̗̖  reason: not valid java name and contains not printable characters */
    public String m72610() {
        return this.f67906;
    }

    /* renamed from: ̙̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    public C22350 m72614() {
        return this.f67905;
    }
}
