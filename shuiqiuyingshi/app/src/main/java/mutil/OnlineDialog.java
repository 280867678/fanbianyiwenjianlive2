package mutil;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Process;
import android.preference.PreferenceManager;
import android.text.Html;
import android.util.Base64;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import com.kuaishou.weapon.p0.C0211;
import com.kwad.sdk.core.imageloader.core.download.BaseImageDownloader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.eclipse.jetty.http.HttpMethods;

/* loaded from: classes8.dex */
public class OnlineDialog extends AsyncTask<String, Exception, C0416> implements DialogInterface.OnClickListener {

    /* renamed from: 　　  reason: not valid java name and contains not printable characters */
    private static SharedPreferences f731;

    /* renamed from: ︁  reason: not valid java name and contains not printable characters */
    private static Activity f733;

    /* renamed from: 　︀  reason: not valid java name and contains not printable characters */
    private static boolean f732 = false;

    /* renamed from: 　  reason: not valid java name and contains not printable characters */
    private static OnlineDialog f730 = new OnlineDialog();

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(C0416 c0416) {
        AlertDialog.Builder builder;
        OnlineDialog onlineDialog;
        C0416 c04162 = c0416;
        super.onPostExecute(c04162);
        if (c04162 != null && !c04162.f751.equals("关")) {
            if (!c04162.f754.startsWith("开") || !C0416.f739.equals(C0416.f740)) {
                String str = c04162.f756;
                Activity activity = f733;
                if (str.equals(m3805("pXT6My4gTj82NxGYm3VW2w=="))) {
                    builder = new AlertDialog.Builder(activity, 5);
                } else if (str.equals(m3805("qqYqjpPJDuzNkTREGtjyLw=="))) {
                    builder = new AlertDialog.Builder(activity, 4);
                } else if (str.equalsIgnoreCase(m3805("uH67aS+UuGLYpIqLEsFD/g=="))) {
                    builder = new AlertDialog.Builder(activity, 3);
                } else if (str.equalsIgnoreCase(m3805("ExuTjIN13KU3QHCSgVZ5Pw=="))) {
                    builder = new AlertDialog.Builder(activity, 2);
                } else if (str.equals(m3805("cgNoU3WYHfLgHQk8tA2CzQ=="))) {
                    builder = new AlertDialog.Builder(activity, 1);
                } else {
                    builder = new AlertDialog.Builder(activity);
                }
                builder.setTitle(Html.fromHtml(c04162.f746)).setMessage(Html.fromHtml(c04162.f748));
                if (c04162.f743.equals("关")) {
                    onlineDialog = this;
                } else {
                    builder.setPositiveButton(c04162.f750, this);
                    onlineDialog = this;
                }
                if (!c04162.f744.equals("关")) {
                    builder.setNegativeButton(c04162.f755, onlineDialog);
                }
                if (!c04162.f758.equals("关")) {
                    builder.setNeutralButton(c04162.f752, onlineDialog);
                }
                AlertDialog create = builder.create();
                if (c04162.f749.equals("关")) {
                    create.setCanceledOnTouchOutside(false);
                }
                if (c04162.f759.equals("开")) {
                    create.getWindow().setDimAmount(0.0f);
                }
                create.show();
                if (c04162.f757.equals("开")) {
                    try {
                        Field declaredField = create.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField.setAccessible(true);
                        declaredField.set(create, Boolean.FALSE);
                    } catch (Exception e) {
                        publishProgress(e);
                    }
                }
                try {
                    Field declaredField2 = AlertDialog.class.getDeclaredField("mAlert");
                    declaredField2.setAccessible(true);
                    Object obj = declaredField2.get(create);
                    Field declaredField3 = obj.getClass().getDeclaredField("mTitleView");
                    declaredField3.setAccessible(true);
                    TextView textView = (TextView) declaredField3.get(obj);
                    if (textView != null) {
                        textView.setTextColor(Color.parseColor(c04162.f745));
                    }
                    Field declaredField4 = obj.getClass().getDeclaredField("mMessageView");
                    declaredField4.setAccessible(true);
                    TextView textView2 = (TextView) declaredField4.get(obj);
                    if (textView2 != null) {
                        textView2.setTextColor(Color.parseColor(c04162.f747));
                    }
                } catch (Exception e2) {
                    publishProgress(e2);
                }
                try {
                    create.getButton(-1).setTextColor(Color.parseColor(c04162.f742));
                } catch (Exception e3) {
                    publishProgress(e3);
                }
                try {
                    create.getButton(-2).setTextColor(Color.parseColor(c04162.f753));
                } catch (Exception e4) {
                    publishProgress(e4);
                }
                try {
                    create.getButton(-3).setTextColor(Color.parseColor(c04162.f760));
                } catch (Exception e5) {
                    publishProgress(e5);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onProgressUpdate(Exception[] excArr) {
        Exception[] excArr2 = excArr;
        super.onProgressUpdate(excArr2);
        Exception exc = excArr2[0];
        String stackTraceString = Log.getStackTraceString(exc);
        if (!f732 || excArr2 == null || exc == null || stackTraceString.isEmpty()) {
            return;
        }
        new AlertDialog.Builder(f733).setTitle(m3805("DMDohhFHQ94eW0MXxQBNmQ==")).setMessage(stackTraceString).setPositiveButton("复制", new DialogInterface$OnClickListenerC0415(this, stackTraceString)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).create().show();
    }

    static {
        Log.d("OnlineDialog", "6.5");
    }

    public static final void show(Activity activity, String str) {
        f733 = activity;
        f731 = PreferenceManager.getDefaultSharedPreferences(activity);
        try {
            String str2 = new String(Base64.decode(str.getBytes("UTF-8"), 0), "UTF-8");
            if (str2.contains("ttp")) {
                str = str2;
            }
        } catch (Exception e) {
        }
        try {
            if (str.startsWith("Eh")) {
                f732 = true;
            } else {
                f732 = false;
            }
            Class.forName("android.os.AsyncTask");
            f730.execute(str.replace("Ehttp", "http"));
        } catch (Exception e2) {
        }
    }

    public static final void showAlways(Activity activity, String str) {
        f733 = activity;
        f731 = PreferenceManager.getDefaultSharedPreferences(activity);
        try {
            String str2 = new String(Base64.decode(str.getBytes("UTF-8"), 0), "UTF-8");
            if (str2.contains("ttp")) {
                str = str2;
            }
        } catch (Exception e) {
        }
        try {
            if (str.startsWith("Eh")) {
                f732 = true;
            } else {
                f732 = false;
            }
            Class.forName("android.os.AsyncTask");
            new OnlineDialog().execute(str.replace("Ehttp", "http"));
        } catch (Exception e2) {
        }
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.AsyncTask
    /* renamed from: 　  reason: not valid java name and contains not printable characters */
    public C0416 doInBackground(String[] strArr) {
        C0416 c0416;
        String str = strArr[0];
        if (str == null || str.trim().isEmpty() || !str.contains("ttp")) {
            publishProgress(new Exception(m3805("QWJrEn1bge8ZMsWxf66kbs8LhqOASMd/reU+j+OFEKA=") + str));
            return null;
        }
        try {
            String m3807 = m3807(str);
            if (m3807 == null || m3807.trim().isEmpty()) {
                publishProgress(new Exception(m3805("yoV9BydWjHbXaVgn5XC9yNn20iDOtUExz7IiOH/nddytCanTZRKWLHsaELlaaC0X")));
                return null;
            }
            try {
            } catch (Exception e) {
                publishProgress(e);
                c0416 = null;
            }
            if (!m3807.contains(m3805("fQjidHAOPJqFHfngYLI3v1wPHRz8NgNqEUnEVN1Tho0=")) || !m3807.contains(m3805("bAL5WjbI1JyMNkbXljC1ijfLK/FERzZ8zXkzDIwMdR4="))) {
                throw new Exception(m3805("WYOdLZ4Bd86/i8DZ3K9TW7zYIw3v2j+01nfCPWcPEmb/UazFNCTQqu3/v/emt38v"));
            }
            c0416 = new C0416();
            int lastIndexOf = m3807.lastIndexOf(m3805("fQjidHAOPJqFHfngYLI3v1wPHRz8NgNqEUnEVN1Tho0="));
            int lastIndexOf2 = m3807.lastIndexOf(m3805("bAL5WjbI1JyMNkbXljC1ijfLK/FERzZ8zXkzDIwMdR4="), lastIndexOf);
            if (lastIndexOf2 == -1) {
                throw new Exception("糟糕 配置不完整");
            }
            C0416.f736 = m3807.substring(lastIndexOf2, lastIndexOf).replace("\\\"", "\"").replace("&lt;", "<").replace("&gt;", ">").replace("<br  />", "<br>").replace("\\u003C", "<").replace("<p><br></p>", "<p></p>").replace("</div><div>", "<br>").replace("</p><p>", "<br>");
            c0416.f751 = m3806(m3805("VK2kF9OtXAgIb25z5BnYhQ=="));
            c0416.f754 = m3806(m3805("ouxl+IhS4IE7mUArEpJRLg=="));
            C0416.f739 = m3806(m3805("2BJqH++xYpnn4doM1V5mbQ=="));
            String str2 = f733.getPackageManager().getPackageInfo(f733.getPackageName(), 0).versionName;
            SharedPreferences sharedPreferences = f731;
            if (str2 == null || str2.isEmpty()) {
                str2 = "";
            }
            C0416.f740 = sharedPreferences.getString("dialogVer", str2);
            c0416.f757 = m3806(m3805("X/3ekiU6vxvA5Ru5yG4rhg=="));
            c0416.f749 = m3806(m3805("tkGM0jJ16AW5wwauWhI3S3wNjsy1OJLZGhmifJ/iGKM="));
            c0416.f756 = m3806(m3805("Dz++jdGW+FWlFi90eS4PfQ=="));
            c0416.f759 = m3806(m3805("+W2iea6BxkygPR5IclJ+rPRTlk6Wzb9FTCo/PWd/mRY="));
            c0416.f746 = m3806(m3805("5h734NuUBysnQfajDejRaw=="));
            c0416.f745 = m3806(m3805("Ap2kLC3wET/CUqmiRikA9g=="));
            c0416.f748 = m3806(m3805("ECtq4EekCzco7k289USJ0A=="));
            c0416.f747 = m3806(m3805("VR/2eD5Z/QXNr9m80uZDzg=="));
            c0416.f743 = m3806(m3805("UjcsfBHKo+Zt2EHb3APrbQ=="));
            c0416.f750 = m3806(m3805("0XHthsQb2Gz30O5jWu8xeDyMFvfdS2x2KS/mqA0K5Qg="));
            c0416.f742 = m3806(m3805("2x8oLGaQ9uzZyyed8ZBi2zJuXPHGmW6P0L5b/ooyjgk="));
            C0416.f741 = m3806(m3805("rOra5OKPNR7ihKz2CKhRx+CbQfT8AWTqD64HZfjthFc="));
            c0416.f744 = m3806(m3805("f6RVqkzETVpW/7xv+inmNQ=="));
            c0416.f755 = m3806(m3805("Ek3/t9Su7Si4y23W05kxgHqxutY1AH4qhkxzPOAiG3E="));
            c0416.f753 = m3806(m3805("X0imWVJ1C6Cqr9BdkHmNXZaYCZnI49QlgX2s+pA013k="));
            C0416.f738 = m3806(m3805("JGDp9BDOJj0zJe4h+lpf2J40qNt8CVGXPE+Kra0XX/M="));
            c0416.f758 = m3806(m3805("xqinNCBsymrb4aZJPsx7pg=="));
            c0416.f752 = m3806(m3805("XSgmDH6Id9jzp4VhdWSTy0QNAkKYDBKff94bJncMJUI="));
            c0416.f760 = m3806(m3805("TrQkJ+PxmCvCTo102I6A2l+8XZmcYEuZBBhZzvmLMR8="));
            C0416.f737 = m3806(m3805("Bjv5dW1Ry+/jW91jDuQjZNljCb/zuovZnah7M8P2/+U="));
            return c0416;
        } catch (Exception e2) {
            publishProgress(e2);
            return null;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        String str;
        String str2;
        String trim = C0416.f741.trim();
        String trim2 = C0416.f738.trim();
        String trim3 = C0416.f737.trim();
        switch (i) {
            case -3:
                if (trim3.startsWith(m3805("ZGr1WYZWKxy1f/1Csjl30A=="))) {
                    try {
                        Field declaredField = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField.setAccessible(true);
                        declaredField.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e) {
                        Toast.makeText(f733, e.toString(), 1).show();
                        return;
                    }
                } else if (trim3.startsWith(m3805("IBxPZUTTYVDzaT/o7+RBgQ=="))) {
                    try {
                        f733.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    } catch (Exception e2) {
                        Toast.makeText(f733, e2.toString(), 1).show();
                        return;
                    }
                } else if (trim3.startsWith(m3805("NgJerjRix2BLCFv3oVoFbg=="))) {
                    try {
                        if (trim3.contains(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f733, trim3.substring(trim3.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                        }
                        f731.edit().putString("dialogVer", C0416.f739).apply();
                        Field declaredField2 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField2.setAccessible(true);
                        declaredField2.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e3) {
                        Toast.makeText(f733, e3.toString(), 1).show();
                        return;
                    }
                } else if (trim3.startsWith(m3805("EYMk2mRaRH8BSPyJLiFK8A=="))) {
                    try {
                        if (trim3.contains(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f733, trim3.substring(trim3.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                            trim3 = trim3.substring(0, trim3.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")));
                        }
                        f733.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(!trim3.contains("href=") ? trim3.substring(2) : trim3.substring(trim3.lastIndexOf("\">") + 2, trim3.lastIndexOf("</a>")))));
                        return;
                    } catch (Exception e4) {
                        Toast.makeText(f733, e4.toString(), 1).show();
                        return;
                    }
                } else if (trim3.startsWith(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    try {
                        Toast.makeText(f733, trim3.substring(2), 1).show();
                        return;
                    } catch (Exception e5) {
                        Toast.makeText(f733, e5.toString(), 1).show();
                        return;
                    }
                } else if (trim3.startsWith("QQ") || trim3.startsWith("qq")) {
                    m3804(trim3);
                    return;
                } else {
                    return;
                }
            case -2:
                if (trim2.startsWith(m3805("ZGr1WYZWKxy1f/1Csjl30A=="))) {
                    try {
                        Field declaredField3 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField3.setAccessible(true);
                        declaredField3.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e6) {
                        Toast.makeText(f733, e6.toString(), 1).show();
                        return;
                    }
                } else if (trim2.startsWith(m3805("IBxPZUTTYVDzaT/o7+RBgQ=="))) {
                    try {
                        f733.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    } catch (Exception e7) {
                        Toast.makeText(f733, e7.toString(), 1).show();
                        return;
                    }
                } else if (trim2.startsWith(m3805("NgJerjRix2BLCFv3oVoFbg=="))) {
                    try {
                        if (trim2.contains(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f733, trim2.substring(trim2.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                        }
                        f731.edit().putString("dialogVer", C0416.f739).apply();
                        Field declaredField4 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField4.setAccessible(true);
                        declaredField4.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e8) {
                        Toast.makeText(f733, e8.toString(), 1).show();
                        return;
                    }
                } else if (trim2.startsWith(m3805("EYMk2mRaRH8BSPyJLiFK8A=="))) {
                    try {
                        if (trim2.contains(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f733, trim2.substring(trim2.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                            str = trim2.substring(0, trim2.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")));
                        } else {
                            str = trim2;
                        }
                        f733.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(!str.contains("href=") ? str.substring(2) : str.substring(str.lastIndexOf("\">") + 2, str.lastIndexOf("</a>")))));
                        return;
                    } catch (Exception e9) {
                        Toast.makeText(f733, e9.toString(), 1).show();
                        return;
                    }
                } else if (trim2.startsWith(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    try {
                        Toast.makeText(f733, trim2.substring(2), 1).show();
                        return;
                    } catch (Exception e10) {
                        Toast.makeText(f733, e10.toString(), 1).show();
                        return;
                    }
                } else if (trim2.startsWith("QQ") || trim2.startsWith("qq")) {
                    m3804(trim2);
                    return;
                } else {
                    return;
                }
            case -1:
                if (trim.startsWith(m3805("ZGr1WYZWKxy1f/1Csjl30A=="))) {
                    try {
                        Field declaredField5 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField5.setAccessible(true);
                        declaredField5.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e11) {
                        Toast.makeText(f733, e11.toString(), 1).show();
                        return;
                    }
                } else if (trim.startsWith(m3805("IBxPZUTTYVDzaT/o7+RBgQ=="))) {
                    try {
                        f733.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    } catch (Exception e12) {
                        Toast.makeText(f733, e12.toString(), 1).show();
                        return;
                    }
                } else if (trim.startsWith(m3805("NgJerjRix2BLCFv3oVoFbg=="))) {
                    try {
                        if (trim.contains(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f733, trim.substring(trim.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                        }
                        f731.edit().putString("dialogVer", C0416.f739).apply();
                        Field declaredField6 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField6.setAccessible(true);
                        declaredField6.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e13) {
                        Toast.makeText(f733, e13.toString(), 1).show();
                        return;
                    }
                } else if (trim.startsWith(m3805("EYMk2mRaRH8BSPyJLiFK8A=="))) {
                    try {
                        if (trim.contains(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f733, trim.substring(trim.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                            str2 = trim.substring(0, trim.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")));
                        } else {
                            str2 = trim;
                        }
                        f733.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(!str2.contains("href=") ? str2.substring(2) : str2.substring(str2.lastIndexOf("\">") + 2, str2.lastIndexOf("</a>")))));
                        return;
                    } catch (Exception e14) {
                        Toast.makeText(f733, e14.toString(), 1).show();
                        return;
                    }
                } else if (trim.startsWith(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    try {
                        Toast.makeText(f733, trim.substring(2), 1).show();
                        return;
                    } catch (Exception e15) {
                        Toast.makeText(f733, e15.toString(), 1).show();
                        return;
                    }
                } else if (trim.startsWith("QQ") || trim.startsWith("qq")) {
                    m3804(trim);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    /* renamed from: 　  reason: not valid java name and contains not printable characters */
    private final void m3804(String str) {
        if (str.contains(m3805("rOHJyHciQlHptt+6NeNqoQ=="))) {
            try {
                if (str.contains(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    Toast.makeText(f733, str.substring(str.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                    str = str.substring(0, str.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")));
                }
                f733.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("mqqapi://card/show_pslcard?src_type=internal&source=sharecard&version=1&uin=" + str.substring(4))));
            } catch (Exception e) {
                if (e instanceof ActivityNotFoundException) {
                    Toast.makeText(f733, m3805("oEJ+jLBJm923j7SrewvVASgQo64qdqnwXdW+1lH+mnI="), 0).show();
                } else {
                    Toast.makeText(f733, e.toString(), 1).show();
                }
            }
        } else if (str.contains(m3805("QIbocZSbLUvlFWmWQ08Jmw=="))) {
            try {
                if (str.contains(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    Toast.makeText(f733, str.substring(str.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                    str = str.substring(0, str.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")));
                }
                f733.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("mqqapi://card/show_pslcard?src_type=internal&version=1&uin=" + str.substring(3) + "&card_type=group&source=qrcode")));
            } catch (Exception e2) {
                if (e2 instanceof ActivityNotFoundException) {
                    Toast.makeText(f733, m3805("oEJ+jLBJm923j7SrewvVASgQo64qdqnwXdW+1lH+mnI="), 0).show();
                } else {
                    Toast.makeText(f733, e2.toString(), 1).show();
                }
            }
        } else if (str.contains(m3805("99ei4uKKBoUJSsRHplIABg=="))) {
            try {
                if (str.contains(m3805("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    Toast.makeText(f733, str.substring(str.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                    str = str.substring(0, str.indexOf(m3805("aBK2OxI211VfDrrmSw3Pfg==")));
                }
                f733.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("mqqwpa://im/chat?chat_type=wpa&uin=" + str.substring(4) + "&version=1&src_type=web")));
            } catch (Exception e3) {
                if (e3 instanceof ActivityNotFoundException) {
                    Toast.makeText(f733, m3805("oEJ+jLBJm923j7SrewvVASgQo64qdqnwXdW+1lH+mnI="), 0).show();
                } else {
                    Toast.makeText(f733, e3.toString(), 1).show();
                }
            }
        }
    }

    /* renamed from: ︁  reason: not valid java name and contains not printable characters */
    private static String m3807(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(HttpMethods.GET);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setReadTimeout(BaseImageDownloader.DEFAULT_HTTP_READ_TIMEOUT);
        httpURLConnection.setConnectTimeout(BaseImageDownloader.DEFAULT_HTTP_READ_TIMEOUT);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (iPhone; U; CPU iPhone OS 4_0 like Mac OS X; en-us) AppleWebKit/532.9 (KHTML, like Gecko) Version/4.0.5 Mobile/8A293 Safari/6531.22.7");
        if (httpURLConnection.getResponseCode() != 200) {
            return "";
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                stringBuffer.append(readLine);
            } else {
                return stringBuffer.toString();
            }
        }
    }

    /* renamed from: 　︀  reason: not valid java name and contains not printable characters */
    private final String m3806(String str) {
        if (str != null) {
            try {
                if (!str.trim().isEmpty()) {
                    String str2 = "〈" + str + "〉";
                    String str3 = "〈/" + str + "〉";
                    String str4 = C0416.f736;
                    return str4.substring(str2.length() + str4.indexOf(str2), C0416.f736.indexOf(str3));
                }
            } catch (Exception e) {
                publishProgress(e);
                return "";
            }
        }
        return "";
    }

    /* renamed from: 　　  reason: not valid java name and contains not printable characters */
    private static String m3805(String str) {
        byte[] bArr = null;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec("qyma".toCharArray(), "$9s1{;1H".getBytes("UTF-8"), 5, 256)).getEncoded(), C0211.f616);
            Cipher cipher = Cipher.getInstance(C0211.f615);
            cipher.init(2, secretKeySpec, new IvParameterSpec("F-=5!2]/9G(<(=uY".getBytes("UTF-8")));
            bArr = cipher.doFinal(Base64.decode(str, 0));
        } catch (Exception e) {
        }
        if (bArr != null) {
            return new String(bArr);
        }
        return str;
    }
}
