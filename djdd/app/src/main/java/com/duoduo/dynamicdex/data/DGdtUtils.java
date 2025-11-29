package com.duoduo.dynamicdex.data;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import com.duoduo.dynamicdex.DuoMobApp;
import com.duoduo.mobads.gdt.IGdtBannerView;
import com.duoduo.mobads.gdt.IGdtNativeAd;
import com.duoduo.mobads.gdt.IGdtNativeAdListener;
import com.duoduo.mobads.gdt.a;
import com.duoduo.mobads.gdt.banner2.IGdtUnifiedBannerADListener;
import com.duoduo.mobads.gdt.banner2.IGdtUnifiedBannerView;
import com.duoduo.mobads.gdt.nativ.IGdtNativeADUnifiedListener;
import com.duoduo.mobads.gdt.nativ.IGdtNativeExpressAD;
import com.duoduo.mobads.gdt.nativ.IGdtNativeExpressADListener;
import com.duoduo.mobads.gdt.nativ.IGdtNativeUnifiedAD;
import com.duoduo.mobads.gdt.splash.IGdtSplashAd;
import com.duoduo.mobads.gdt.splash.IGdtSplashAdListener;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.util.Map;

/* loaded from: classes.dex */
public class DGdtUtils implements IAdUtils {
    private Class<?> mGdtNativeClazz = null;
    private Class<?> mSplashAdClazz = null;
    private Class<?> mBannerClazz = null;
    private Class<?> mNativeExpressClazz = null;
    private Class<?> mUnifiedBannerClazz = null;
    private Class<?> mNativeUnifiedADClazz = null;
    private boolean mCopySuc = false;

    private boolean copyJar(String str, ClassLoader classLoader) {
        String intern = m2878("樅踼轾ﾎ樿踀轠ﾒ樿踓轣ﾊ樇踊轡").intern();
        if (this.mGdtNativeClazz == null) {
            return false;
        }
        try {
            String intern2 = m2878("橏踂轼ﾌ樅踗轼\uffd0樇踇轻ﾠ樐踏轺ﾘ樉踍輠ﾘ樄踗轮ﾛ樖蹑輡ﾕ樁踑").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(DuoMobApp.Ins.getApp().getDir(intern, 0).getAbsolutePath());
            sb.append(File.separator);
            sb.append(m2878("樇踇轻ﾠ樐踏轺ﾘ樉踍輡ﾕ樁踑").intern());
            boolean z = innerCp(intern2, sb.toString());
            String intern3 = m2878("橏踂轼ﾌ樅踗轼\uffd0樇踇轻ﾠ樐踏轺ﾘ樉踍輡ﾕ樁踑輡ﾌ樉踄").intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(DuoMobApp.Ins.getApp().getDir(intern, 0).getAbsolutePath());
            sb2.append(File.separator);
            sb2.append(m2878("樇踇轻ﾠ樐踏轺ﾘ樉踍輡ﾕ樁踑輡ﾌ樉踄").intern());
            boolean z2 = z && innerCp(intern3, sb2.toString());
            String intern4 = m2878("橏踂轼ﾌ樅踗轼\uffd0樕踓轫ﾞ樔踆轐ﾓ樃").intern();
            String str2 = DuoMobApp.Ins.getApp().getDir(intern, 0).getAbsolutePath() + File.separator + m2878("樕踓轫ﾞ樔踆轐ﾓ樃").intern();
            if (z2) {
                return innerCp(intern4, str2);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean innerCp(String str, String str2) {
        try {
            if (this.mGdtNativeClazz == null) {
                return false;
            }
            File file = new File(str2);
            InputStream resourceAsStream = this.mGdtNativeClazz.getResourceAsStream(str);
            if (resourceAsStream == null) {
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = resourceAsStream.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    resourceAsStream.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return true;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ًٍٍٍٍٍَُُِِّّّٜٟٕٕٖٜٟٜٕٔٙٔٗٝٓٗٝٗٞٞٗٞٝٞ٘ٔ  reason: not valid java name and contains not printable characters */
    private static int m2877(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-354236129);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًُُُُِِِّّّْْْٜٕٜٟٖٕٚٔٔٛٙٔٞٔٛٛٚٛٞٝٛٔٔ  reason: not valid java name and contains not printable characters */
    private static String m2878(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27232));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36451));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36623));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public IGdtBannerView getBannerView(Activity activity, String str, String str2) {
        Class<?> cls;
        if (this.mCopySuc && (cls = this.mBannerClazz) != null) {
            try {
                Constructor<?> constructor = cls.getConstructor(Activity.class, String.class, String.class);
                if (constructor != null) {
                    return (IGdtBannerView) constructor.newInstance(activity, str, str2);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public IGdtNativeAd getNativeAd(Context context, String str, String str2, IGdtNativeAdListener iGdtNativeAdListener) {
        Class<?> cls;
        if (this.mCopySuc && (cls = this.mGdtNativeClazz) != null) {
            try {
                Constructor<?> constructor = cls.getConstructor(Context.class, String.class, String.class, IGdtNativeAdListener.class);
                if (constructor != null) {
                    return (IGdtNativeAd) constructor.newInstance(context, str, str2, iGdtNativeAdListener);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public IGdtNativeExpressAD getNativeExpressAD(Context context, a aVar, String str, String str2, IGdtNativeExpressADListener iGdtNativeExpressADListener) {
        Class<?> cls;
        if (this.mCopySuc && (cls = this.mNativeExpressClazz) != null) {
            try {
                Constructor<?> constructor = cls.getConstructor(Context.class, a.class, String.class, String.class, IGdtNativeExpressADListener.class);
                if (constructor != null) {
                    return (IGdtNativeExpressAD) constructor.newInstance(context, aVar, str, str2, iGdtNativeExpressADListener);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public IGdtNativeUnifiedAD getNativeUnifiedAD(Context context, String str, String str2, IGdtNativeADUnifiedListener iGdtNativeADUnifiedListener) {
        Class<?> cls;
        if (this.mCopySuc && (cls = this.mNativeUnifiedADClazz) != null) {
            try {
                Constructor<?> constructor = cls.getConstructor(Context.class, String.class, String.class, IGdtNativeADUnifiedListener.class);
                if (constructor != null) {
                    return (IGdtNativeUnifiedAD) constructor.newInstance(context, str, str2, iGdtNativeADUnifiedListener);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public IGdtSplashAd getSplashAd(Activity activity, String str, String str2, IGdtSplashAdListener iGdtSplashAdListener) {
        Class<?> cls;
        if (this.mCopySuc && (cls = this.mSplashAdClazz) != null) {
            try {
                Constructor<?> constructor = cls.getConstructor(Activity.class, String.class, String.class, IGdtSplashAdListener.class);
                if (constructor != null) {
                    return (IGdtSplashAd) constructor.newInstance(activity, str, str2, iGdtSplashAdListener);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public IGdtUnifiedBannerView getUnifiedBannerView(Activity activity, String str, String str2, IGdtUnifiedBannerADListener iGdtUnifiedBannerADListener) {
        Class<?> cls;
        if (this.mCopySuc && (cls = this.mUnifiedBannerClazz) != null) {
            try {
                Constructor<?> constructor = cls.getConstructor(Activity.class, String.class, String.class, IGdtUnifiedBannerADListener.class);
                if (constructor != null) {
                    return (IGdtUnifiedBannerView) constructor.newInstance(activity, str, str2, iGdtUnifiedBannerADListener);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // com.duoduo.dynamicdex.data.IAdUtils
    public boolean isEmpty() {
        return this.mGdtNativeClazz == null && this.mSplashAdClazz == null && this.mBannerClazz == null;
    }

    @Override // com.duoduo.dynamicdex.data.IAdUtils
    public void load(String str, ClassLoader classLoader) {
        if (classLoader != null) {
            try {
                this.mGdtNativeClazz = classLoader.loadClass(m2878("樃踌轢\uffd1樄踖轠ﾛ樕踌輡ﾒ樏踁轮ﾛ樓蹍轸ﾍ樁踓轿ﾚ樒蹍轨ﾛ樔蹍轈ﾛ樔踭轮ﾋ樉踕轪ﾾ樄踴载ﾞ樐踓轪ﾍ").intern());
            } catch (Exception unused) {
            }
            try {
                this.mSplashAdClazz = classLoader.loadClass(m2878("樃踌轢\uffd1樄踖轠ﾛ樕踌輡ﾒ樏踁轮ﾛ樓蹍轸ﾍ樁踓轿ﾚ樒蹍轨ﾛ樔蹍轼ﾏ樌踂轼ﾗ橎踤轫ﾋ模踇轜ﾏ樌踂轼ﾗ樷踑轮ﾏ樐踆载").intern());
            } catch (Exception unused2) {
            }
            try {
                this.mBannerClazz = classLoader.loadClass(m2878("樃踌轢\uffd1樄踖轠ﾛ樕踌輡ﾒ樏踁轮ﾛ樓蹍轸ﾍ樁踓轿ﾚ樒蹍轨ﾛ樔蹍轈ﾛ樔踡轮ﾑ樎踆载ﾩ樉踆轸ﾨ樒踂轿ﾏ樅踑").intern());
            } catch (Exception unused3) {
            }
            try {
                this.mNativeExpressClazz = classLoader.loadClass(m2878("樃踌轢\uffd1樄踖轠ﾛ樕踌輡ﾒ樏踁轮ﾛ樓蹍轸ﾍ樁踓轿ﾚ樒蹍轨ﾛ樔蹍轡ﾞ樔踊轹\uffd1樧踇轻ﾱ樁踗车ﾉ樅踦轷ﾏ樒踆轼ﾌ模踧轘ﾍ樁踓轿ﾚ樒").intern());
            } catch (Exception unused4) {
            }
            try {
                this.mUnifiedBannerClazz = classLoader.loadClass(m2878("樃踌轢\uffd1樄踖轠ﾛ樕踌輡ﾒ樏踁轮ﾛ樓蹍轸ﾍ樁踓轿ﾚ樒蹍轨ﾛ樔蹍轭ﾞ樎踍轪ﾍ橒蹍轈ﾛ樔踶轡ﾖ樆踊轪ﾛ樢踂轡ﾑ樅踑轙ﾖ樅踔轘ﾍ樁踓轿ﾚ樒").intern());
            } catch (Exception unused5) {
            }
            try {
                this.mNativeUnifiedADClazz = classLoader.loadClass(m2878("樃踌轢\uffd1樄踖轠ﾛ樕踌輡ﾒ樏踁轮ﾛ樓蹍轸ﾍ樁踓轿ﾚ樒蹍轨ﾛ樔蹍轡ﾞ樔踊轹\uffd1樧踇轻ﾱ樁踗车ﾉ樅踶轡ﾖ樆踊轪ﾛ模踧轘ﾍ樁踓轿ﾚ樒").intern());
            } catch (Exception e2) {
                Log.e(m2878("樓").intern(), e2.getMessage());
            }
            try {
                this.mCopySuc = copyJar(str, classLoader);
            } catch (Exception unused6) {
            }
        }
    }

    public IGdtSplashAd getSplashAd(Activity activity, String str, String str2, IGdtSplashAdListener iGdtSplashAdListener, int i2) {
        Class<?> cls;
        if (this.mCopySuc && (cls = this.mSplashAdClazz) != null) {
            try {
                Constructor<?> constructor = cls.getConstructor(Activity.class, String.class, String.class, IGdtSplashAdListener.class, Integer.class);
                if (constructor != null) {
                    return (IGdtSplashAd) constructor.newInstance(activity, str, str2, iGdtSplashAdListener, Integer.valueOf(i2));
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public IGdtSplashAd getSplashAd(Activity activity, View view, String str, String str2, IGdtSplashAdListener iGdtSplashAdListener, int i2) {
        Class<?> cls;
        if (this.mCopySuc && (cls = this.mSplashAdClazz) != null) {
            try {
                Constructor<?> constructor = cls.getConstructor(Activity.class, View.class, String.class, String.class, IGdtSplashAdListener.class, Integer.class);
                if (constructor != null) {
                    return (IGdtSplashAd) constructor.newInstance(activity, view, str, str2, iGdtSplashAdListener, Integer.valueOf(i2));
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public IGdtSplashAd getSplashAd(Activity activity, View view, String str, String str2, IGdtSplashAdListener iGdtSplashAdListener, int i2, Map map) {
        Class<?> cls;
        if (this.mCopySuc && (cls = this.mSplashAdClazz) != null) {
            try {
                Constructor<?> constructor = cls.getConstructor(Activity.class, View.class, String.class, String.class, IGdtSplashAdListener.class, Integer.class, Map.class);
                if (constructor != null) {
                    return (IGdtSplashAd) constructor.newInstance(activity, view, str, str2, iGdtSplashAdListener, Integer.valueOf(i2), map);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
