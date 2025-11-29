package com.tencent.smtt.sdk;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsReaderView.ReaderCallback;

public class ReaderWizard {
    private DexLoader a;
    private ReaderCallback b;

    public ReaderWizard(ReaderCallback readerCallback) {
        this.a = null;
        this.b = null;
        this.a = a();
        this.b = readerCallback;
    }

    private static DexLoader a() {
        u c = f.a(true).c();
        return c != null ? c.b() : null;
    }

    public static Drawable getResDrawable(int i) {
        DexLoader a = a();
        if (a != null) {
            Object invokeStaticMethod = a.invokeStaticMethod("com.tencent.tbs.reader.TbsReader", "getResDrawable", new Class[]{Integer.class}, Integer.valueOf(i));
            if (invokeStaticMethod instanceof Drawable) {
                return (Drawable) invokeStaticMethod;
            }
        }
        return null;
    }

    public static String getResString(int i) {
        DexLoader a = a();
        if (a != null) {
            Object invokeStaticMethod = a.invokeStaticMethod("com.tencent.tbs.reader.TbsReader", "getResString", new Class[]{Integer.class}, Integer.valueOf(i));
            if (invokeStaticMethod instanceof String) {
                return (String) invokeStaticMethod;
            }
        }
        return "";
    }

    public static boolean isSupportCurrentPlatform(Context context) {
        DexLoader a = a();
        if (a == null) {
            return false;
        }
        Object invokeStaticMethod = a.invokeStaticMethod("com.tencent.tbs.reader.TbsReader", "isSupportCurrentPlatform", new Class[]{Context.class}, context);
        return invokeStaticMethod instanceof Boolean ? ((Boolean) invokeStaticMethod).booleanValue() : false;
    }

    public static boolean isSupportExt(String str) {
        DexLoader a = a();
        if (a == null) {
            return false;
        }
        Object invokeStaticMethod = a.invokeStaticMethod("com.tencent.tbs.reader.TbsReader", "isSupportExt", new Class[]{String.class}, str);
        return invokeStaticMethod instanceof Boolean ? ((Boolean) invokeStaticMethod).booleanValue() : false;
    }

    public boolean checkPlugin(Object obj, Context context, String str, boolean z) {
        String str2;
        DexLoader dexLoader = this.a;
        String str3 = "ReaderWizard";
        if (dexLoader == null) {
            str2 = "checkPlugin:Unexpect null object!";
        } else {
            Object obj2 = obj;
            obj = dexLoader.invokeMethod(obj2, "com.tencent.tbs.reader.TbsReader", "checkPlugin", new Class[]{Context.class, String.class, Boolean.class}, context, str, Boolean.valueOf(z));
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            str2 = "Unexpect return value type of call checkPlugin!";
        }
        Log.e(str3, str2);
        return false;
    }

    public void destroy(Object obj) {
        this.b = null;
        DexLoader dexLoader = this.a;
        if (dexLoader != null) {
            if (obj != null) {
                Object obj2 = obj;
                dexLoader.invokeMethod(obj2, "com.tencent.tbs.reader.TbsReader", "destroy", new Class[0], new Object[0]);
                return;
            }
        }
        Log.e("ReaderWizard", "destroy:Unexpect null object!");
    }

    public void doCommand(Object obj, Integer num, Object obj2, Object obj3) {
        Class cls = Object.class;
        DexLoader dexLoader = this.a;
        if (dexLoader == null) {
            Log.e("ReaderWizard", "doCommand:Unexpect null object!");
            return;
        }
        Class[] clsArr = new Class[]{Integer.class, cls, cls};
        Object[] objArr = new Object[]{new Integer(num.intValue()), obj2, obj3};
        dexLoader.invokeMethod(obj, "com.tencent.tbs.reader.TbsReader", "doCommand", clsArr, objArr);
    }

    public Object getTbsReader() {
        return this.a.newInstance("com.tencent.tbs.reader.TbsReader", new Class[0], new Object[0]);
    }

    public boolean initTbsReader(Object obj, Context context) {
        String str;
        DexLoader dexLoader = this.a;
        String str2 = "ReaderWizard";
        if (dexLoader != null) {
            if (obj != null) {
                Object obj2 = obj;
                obj = dexLoader.invokeMethod(obj2, "com.tencent.tbs.reader.TbsReader", "init", new Class[]{Context.class, DexLoader.class, Object.class}, context, dexLoader, this);
                if (obj instanceof Boolean) {
                    return ((Boolean) obj).booleanValue();
                }
                str = "Unexpect return value type of call initTbsReader!";
                Log.e(str2, str);
                return false;
            }
        }
        str = "initTbsReader:Unexpect null object!";
        Log.e(str2, str);
        return false;
    }

    public void onCallBackAction(Integer num, Object obj, Object obj2) {
        ReaderCallback readerCallback = this.b;
        if (readerCallback != null) {
            readerCallback.onCallBackAction(num, obj, obj2);
        }
    }

    public void onSizeChanged(Object obj, int i, int i2) {
        DexLoader dexLoader = this.a;
        if (dexLoader == null) {
            Log.e("ReaderWizard", "onSizeChanged:Unexpect null object!");
            return;
        }
        Object[] objArr = new Object[]{new Integer(i), new Integer(i2)};
        Object obj2 = obj;
        dexLoader.invokeMethod(obj2, "com.tencent.tbs.reader.TbsReader", "onSizeChanged", new Class[]{Integer.class, Integer.class}, objArr);
    }

    public boolean openFile(Object obj, Context context, Bundle bundle, FrameLayout frameLayout) {
        String str;
        DexLoader dexLoader = this.a;
        String str2 = "ReaderWizard";
        if (dexLoader == null) {
            str = "openFile:Unexpect null object!";
        } else {
            Object obj2 = obj;
            obj = dexLoader.invokeMethod(obj2, "com.tencent.tbs.reader.TbsReader", "openFile", new Class[]{Context.class, Bundle.class, FrameLayout.class}, context, bundle, frameLayout);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            str = "Unexpect return value type of call openFile!";
        }
        Log.e(str2, str);
        return false;
    }

    public void userStatistics(Object obj, String str) {
        DexLoader dexLoader = this.a;
        if (dexLoader == null) {
            Log.e("ReaderWizard", "userStatistics:Unexpect null object!");
            return;
        }
        Object obj2 = obj;
        dexLoader.invokeMethod(obj2, "com.tencent.tbs.reader.TbsReader", "userStatistics", new Class[]{String.class}, str);
    }
}
