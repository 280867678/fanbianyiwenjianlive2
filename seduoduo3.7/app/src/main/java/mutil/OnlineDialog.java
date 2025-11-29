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

/* loaded from: classes4.dex */
public class OnlineDialog extends AsyncTask<String, Exception, C5215> implements DialogInterface.OnClickListener {

    /* renamed from: 　　 */
    private static SharedPreferences f41095;

    /* renamed from: ︁ */
    private static Activity f41097;

    /* renamed from: 　︀ */
    private static boolean f41096 = false;

    /* renamed from: 　 */
    private static OnlineDialog f41094 = new OnlineDialog();

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(C5215 r7) {
        AlertDialog.Builder builder;
        OnlineDialog onlineDialog;
        C5215 r72 = r7;
        super.onPostExecute(r72);
        if (r72 != null && !r72.f41106.equals("关")) {
            if (!r72.f41107.startsWith("开") || !C5215.f41103.equals(C5215.f41104)) {
                String str = r72.f41108;
                Activity activity = f41097;
                if (str.equals(m3527("pXT6My4gTj82NxGYm3VW2w=="))) {
                    builder = new AlertDialog.Builder(activity, 5);
                } else if (str.equals(m3527("qqYqjpPJDuzNkTREGtjyLw=="))) {
                    builder = new AlertDialog.Builder(activity, 4);
                } else if (str.equalsIgnoreCase(m3527("uH67aS+UuGLYpIqLEsFD/g=="))) {
                    builder = new AlertDialog.Builder(activity, 3);
                } else if (str.equalsIgnoreCase(m3527("ExuTjIN13KU3QHCSgVZ5Pw=="))) {
                    builder = new AlertDialog.Builder(activity, 2);
                } else if (str.equals(m3527("cgNoU3WYHfLgHQk8tA2CzQ=="))) {
                    builder = new AlertDialog.Builder(activity, 1);
                } else {
                    builder = new AlertDialog.Builder(activity);
                }
                builder.setTitle(Html.fromHtml(r72.f44827)).setMessage(Html.fromHtml(r72.f44829));
                if (r72.f44824.equals("关")) {
                    onlineDialog = this;
                } else {
                    builder.setPositiveButton(r72.f44831, this);
                    onlineDialog = this;
                }
                if (!r72.f44825.equals("关")) {
                    builder.setNegativeButton(r72.f44834, onlineDialog);
                }
                if (!r72.f44835.equals("关")) {
                    builder.setNeutralButton(r72.f44832, onlineDialog);
                }
                AlertDialog create = builder.create();
                if (r72.f44830.equals("关")) {
                    create.setCanceledOnTouchOutside(false);
                }
                if (r72.f41110.equals("开")) {
                    create.getWindow().setDimAmount(0.0f);
                }
                create.show();
                if (r72.f41109.equals("开")) {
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
                        textView.setTextColor(Color.parseColor(r72.f44826));
                    }
                    Field declaredField4 = obj.getClass().getDeclaredField("mMessageView");
                    declaredField4.setAccessible(true);
                    TextView textView2 = (TextView) declaredField4.get(obj);
                    if (textView2 != null) {
                        textView2.setTextColor(Color.parseColor(r72.f44828));
                    }
                } catch (Exception e2) {
                    publishProgress(e2);
                }
                try {
                    create.getButton(-1).setTextColor(Color.parseColor(r72.f44823));
                } catch (Exception e3) {
                    publishProgress(e3);
                }
                try {
                    create.getButton(-2).setTextColor(Color.parseColor(r72.f44833));
                } catch (Exception e4) {
                    publishProgress(e4);
                }
                try {
                    create.getButton(-3).setTextColor(Color.parseColor(r72.f44836));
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
        if (f41096 && excArr2 != null && exc != null && !stackTraceString.isEmpty()) {
            new AlertDialog.Builder(f41097).setTitle(m3527("DMDohhFHQ94eW0MXxQBNmQ==")).setMessage(stackTraceString).setPositiveButton("复制", new DialogInterface$OnClickListenerC5214(this, stackTraceString)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).create().show();
        }
    }

    static {
        Log.d("OnlineDialog", "6.5");
    }

    public static final void show(Activity activity, String str) {
        f41097 = activity;
        f41095 = PreferenceManager.getDefaultSharedPreferences(activity);
        try {
            String str2 = new String(Base64.decode(str.getBytes("UTF-8"), 0), "UTF-8");
            if (str2.contains("ttp")) {
                str = str2;
            }
        } catch (Exception e) {
        }
        try {
            if (str.startsWith("Eh")) {
                f41096 = true;
            } else {
                f41096 = false;
            }
            Class.forName("android.os.AsyncTask");
            f41094.execute(str.replace("Ehttp", "http"));
        } catch (Exception e2) {
        }
    }

    public static final void showAlways(Activity activity, String str) {
        f41097 = activity;
        f41095 = PreferenceManager.getDefaultSharedPreferences(activity);
        try {
            String str2 = new String(Base64.decode(str.getBytes("UTF-8"), 0), "UTF-8");
            if (str2.contains("ttp")) {
                str = str2;
            }
        } catch (Exception e) {
        }
        try {
            if (str.startsWith("Eh")) {
                f41096 = true;
            } else {
                f41096 = false;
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
    /* renamed from: 　 */
    public C5215 doInBackground(String[] strArr) {
        C5215 r0;
        String str = strArr[0];
        if (str == null || str.trim().isEmpty() || !str.contains("ttp")) {
            publishProgress(new Exception(m3527("QWJrEn1bge8ZMsWxf66kbs8LhqOASMd/reU+j+OFEKA=") + str));
            return null;
        }
        try {
            String str2 = m3525(str);
            if (str2 == null || str2.trim().isEmpty()) {
                publishProgress(new Exception(m3527("yoV9BydWjHbXaVgn5XC9yNn20iDOtUExz7IiOH/nddytCanTZRKWLHsaELlaaC0X")));
                return null;
            }
            try {
            } catch (Exception e) {
                publishProgress(e);
                r0 = null;
            }
            if (!str2.contains(m3527("fQjidHAOPJqFHfngYLI3v1wPHRz8NgNqEUnEVN1Tho0=")) || !str2.contains(m3527("bAL5WjbI1JyMNkbXljC1ijfLK/FERzZ8zXkzDIwMdR4="))) {
                throw new Exception(m3527("WYOdLZ4Bd86/i8DZ3K9TW7zYIw3v2j+01nfCPWcPEmb/UazFNCTQqu3/v/emt38v"));
            }
            r0 = new C5215();
            int lastIndexOf = str2.lastIndexOf(m3527("fQjidHAOPJqFHfngYLI3v1wPHRz8NgNqEUnEVN1Tho0="));
            int lastIndexOf2 = str2.lastIndexOf(m3527("bAL5WjbI1JyMNkbXljC1ijfLK/FERzZ8zXkzDIwMdR4="), lastIndexOf);
            if (lastIndexOf2 == -1) {
                throw new Exception("糟糕 配置不完整");
            }
            C5215.f41100 = str2.substring(lastIndexOf2, lastIndexOf).replace("\\\"", "\"").replace("&lt;", "<").replace("&gt;", ">").replace("<br  />", "<br>").replace("\\u003C", "<").replace("<p><br></p>", "<p></p>").replace("</div><div>", "<br>").replace("</p><p>", "<br>");
            r0.f41106 = m3526(m3527("VK2kF9OtXAgIb25z5BnYhQ=="));
            r0.f41107 = m3526(m3527("ouxl+IhS4IE7mUArEpJRLg=="));
            C5215.f41103 = m3526(m3527("2BJqH++xYpnn4doM1V5mbQ=="));
            String str3 = f41097.getPackageManager().getPackageInfo(f41097.getPackageName(), 0).versionName;
            SharedPreferences sharedPreferences = f41095;
            if (str3 == null || str3.isEmpty()) {
                str3 = "";
            }
            C5215.f41104 = sharedPreferences.getString("dialogVer", str3);
            r0.f41109 = m3526(m3527("X/3ekiU6vxvA5Ru5yG4rhg=="));
            r0.f44830 = m3526(m3527("tkGM0jJ16AW5wwauWhI3S3wNjsy1OJLZGhmifJ/iGKM="));
            r0.f41108 = m3526(m3527("Dz++jdGW+FWlFi90eS4PfQ=="));
            r0.f41110 = m3526(m3527("+W2iea6BxkygPR5IclJ+rPRTlk6Wzb9FTCo/PWd/mRY="));
            r0.f44827 = m3526(m3527("5h734NuUBysnQfajDejRaw=="));
            r0.f44826 = m3526(m3527("Ap2kLC3wET/CUqmiRikA9g=="));
            r0.f44829 = m3526(m3527("ECtq4EekCzco7k289USJ0A=="));
            r0.f44828 = m3526(m3527("VR/2eD5Z/QXNr9m80uZDzg=="));
            r0.f44824 = m3526(m3527("UjcsfBHKo+Zt2EHb3APrbQ=="));
            r0.f44831 = m3526(m3527("0XHthsQb2Gz30O5jWu8xeDyMFvfdS2x2KS/mqA0K5Qg="));
            r0.f44823 = m3526(m3527("2x8oLGaQ9uzZyyed8ZBi2zJuXPHGmW6P0L5b/ooyjgk="));
            C5215.f41105 = m3526(m3527("rOra5OKPNR7ihKz2CKhRx+CbQfT8AWTqD64HZfjthFc="));
            r0.f44825 = m3526(m3527("f6RVqkzETVpW/7xv+inmNQ=="));
            r0.f44834 = m3526(m3527("Ek3/t9Su7Si4y23W05kxgHqxutY1AH4qhkxzPOAiG3E="));
            r0.f44833 = m3526(m3527("X0imWVJ1C6Cqr9BdkHmNXZaYCZnI49QlgX2s+pA013k="));
            C5215.f41102 = m3526(m3527("JGDp9BDOJj0zJe4h+lpf2J40qNt8CVGXPE+Kra0XX/M="));
            r0.f44835 = m3526(m3527("xqinNCBsymrb4aZJPsx7pg=="));
            r0.f44832 = m3526(m3527("XSgmDH6Id9jzp4VhdWSTy0QNAkKYDBKff94bJncMJUI="));
            r0.f44836 = m3526(m3527("TrQkJ+PxmCvCTo102I6A2l+8XZmcYEuZBBhZzvmLMR8="));
            C5215.f41101 = m3526(m3527("Bjv5dW1Ry+/jW91jDuQjZNljCb/zuovZnah7M8P2/+U="));
            return r0;
        } catch (Exception e2) {
            publishProgress(e2);
            return null;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        String str;
        String str2;
        String trim = C5215.f41105.trim();
        String trim2 = C5215.f41102.trim();
        String trim3 = C5215.f41101.trim();
        switch (i) {
            case -3:
                if (trim3.startsWith(m3527("ZGr1WYZWKxy1f/1Csjl30A=="))) {
                    try {
                        Field declaredField = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField.setAccessible(true);
                        declaredField.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e) {
                        Toast.makeText(f41097, e.toString(), 1).show();
                        return;
                    }
                } else if (trim3.startsWith(m3527("IBxPZUTTYVDzaT/o7+RBgQ=="))) {
                    try {
                        f41097.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    } catch (Exception e2) {
                        Toast.makeText(f41097, e2.toString(), 1).show();
                        return;
                    }
                } else if (trim3.startsWith(m3527("NgJerjRix2BLCFv3oVoFbg=="))) {
                    try {
                        if (trim3.contains(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f41097, trim3.substring(trim3.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                        }
                        f41095.edit().putString("dialogVer", C5215.f41103).apply();
                        Field declaredField2 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField2.setAccessible(true);
                        declaredField2.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e3) {
                        Toast.makeText(f41097, e3.toString(), 1).show();
                        return;
                    }
                } else if (trim3.startsWith(m3527("EYMk2mRaRH8BSPyJLiFK8A=="))) {
                    try {
                        if (trim3.contains(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f41097, trim3.substring(trim3.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                            trim3 = trim3.substring(0, trim3.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")));
                        }
                        f41097.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(!trim3.contains("href=") ? trim3.substring(2) : trim3.substring(trim3.lastIndexOf("\">") + 2, trim3.lastIndexOf("</a>")))));
                        return;
                    } catch (Exception e4) {
                        Toast.makeText(f41097, e4.toString(), 1).show();
                        return;
                    }
                } else if (trim3.startsWith(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    try {
                        Toast.makeText(f41097, trim3.substring(2), 1).show();
                        return;
                    } catch (Exception e5) {
                        Toast.makeText(f41097, e5.toString(), 1).show();
                        return;
                    }
                } else if (trim3.startsWith("QQ") || trim3.startsWith("qq")) {
                    m3529(trim3);
                    return;
                } else {
                    return;
                }
            case -2:
                if (trim2.startsWith(m3527("ZGr1WYZWKxy1f/1Csjl30A=="))) {
                    try {
                        Field declaredField3 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField3.setAccessible(true);
                        declaredField3.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e6) {
                        Toast.makeText(f41097, e6.toString(), 1).show();
                        return;
                    }
                } else if (trim2.startsWith(m3527("IBxPZUTTYVDzaT/o7+RBgQ=="))) {
                    try {
                        f41097.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    } catch (Exception e7) {
                        Toast.makeText(f41097, e7.toString(), 1).show();
                        return;
                    }
                } else if (trim2.startsWith(m3527("NgJerjRix2BLCFv3oVoFbg=="))) {
                    try {
                        if (trim2.contains(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f41097, trim2.substring(trim2.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                        }
                        f41095.edit().putString("dialogVer", C5215.f41103).apply();
                        Field declaredField4 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField4.setAccessible(true);
                        declaredField4.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e8) {
                        Toast.makeText(f41097, e8.toString(), 1).show();
                        return;
                    }
                } else if (trim2.startsWith(m3527("EYMk2mRaRH8BSPyJLiFK8A=="))) {
                    try {
                        if (trim2.contains(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f41097, trim2.substring(trim2.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                            str = trim2.substring(0, trim2.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")));
                        } else {
                            str = trim2;
                        }
                        f41097.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(!str.contains("href=") ? str.substring(2) : str.substring(str.lastIndexOf("\">") + 2, str.lastIndexOf("</a>")))));
                        return;
                    } catch (Exception e9) {
                        Toast.makeText(f41097, e9.toString(), 1).show();
                        return;
                    }
                } else if (trim2.startsWith(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    try {
                        Toast.makeText(f41097, trim2.substring(2), 1).show();
                        return;
                    } catch (Exception e10) {
                        Toast.makeText(f41097, e10.toString(), 1).show();
                        return;
                    }
                } else if (trim2.startsWith("QQ") || trim2.startsWith("qq")) {
                    m3529(trim2);
                    return;
                } else {
                    return;
                }
            case -1:
                if (trim.startsWith(m3527("ZGr1WYZWKxy1f/1Csjl30A=="))) {
                    try {
                        Field declaredField5 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField5.setAccessible(true);
                        declaredField5.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e11) {
                        Toast.makeText(f41097, e11.toString(), 1).show();
                        return;
                    }
                } else if (trim.startsWith(m3527("IBxPZUTTYVDzaT/o7+RBgQ=="))) {
                    try {
                        f41097.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    } catch (Exception e12) {
                        Toast.makeText(f41097, e12.toString(), 1).show();
                        return;
                    }
                } else if (trim.startsWith(m3527("NgJerjRix2BLCFv3oVoFbg=="))) {
                    try {
                        if (trim.contains(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f41097, trim.substring(trim.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                        }
                        f41095.edit().putString("dialogVer", C5215.f41103).apply();
                        Field declaredField6 = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
                        declaredField6.setAccessible(true);
                        declaredField6.set(dialogInterface, Boolean.TRUE);
                        return;
                    } catch (Exception e13) {
                        Toast.makeText(f41097, e13.toString(), 1).show();
                        return;
                    }
                } else if (trim.startsWith(m3527("EYMk2mRaRH8BSPyJLiFK8A=="))) {
                    try {
                        if (trim.contains(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                            Toast.makeText(f41097, trim.substring(trim.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                            str2 = trim.substring(0, trim.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")));
                        } else {
                            str2 = trim;
                        }
                        f41097.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(!str2.contains("href=") ? str2.substring(2) : str2.substring(str2.lastIndexOf("\">") + 2, str2.lastIndexOf("</a>")))));
                        return;
                    } catch (Exception e14) {
                        Toast.makeText(f41097, e14.toString(), 1).show();
                        return;
                    }
                } else if (trim.startsWith(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    try {
                        Toast.makeText(f41097, trim.substring(2), 1).show();
                        return;
                    } catch (Exception e15) {
                        Toast.makeText(f41097, e15.toString(), 1).show();
                        return;
                    }
                } else if (trim.startsWith("QQ") || trim.startsWith("qq")) {
                    m3529(trim);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    /* renamed from: 　 */
    private final void m3529(String str) {
        if (str.contains(m3527("rOHJyHciQlHptt+6NeNqoQ=="))) {
            try {
                if (str.contains(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    Toast.makeText(f41097, str.substring(str.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                    str = str.substring(0, str.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")));
                }
                f41097.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("mqqapi://card/show_pslcard?src_type=internal&source=sharecard&version=1&uin=" + str.substring(4))));
            } catch (Exception e) {
                if (e instanceof ActivityNotFoundException) {
                    Toast.makeText(f41097, m3527("oEJ+jLBJm923j7SrewvVASgQo64qdqnwXdW+1lH+mnI="), 0).show();
                } else {
                    Toast.makeText(f41097, e.toString(), 1).show();
                }
            }
        } else if (str.contains(m3527("QIbocZSbLUvlFWmWQ08Jmw=="))) {
            try {
                if (str.contains(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    Toast.makeText(f41097, str.substring(str.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                    str = str.substring(0, str.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")));
                }
                f41097.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("mqqapi://card/show_pslcard?src_type=internal&version=1&uin=" + str.substring(3) + "&card_type=group&source=qrcode")));
            } catch (Exception e2) {
                if (e2 instanceof ActivityNotFoundException) {
                    Toast.makeText(f41097, m3527("oEJ+jLBJm923j7SrewvVASgQo64qdqnwXdW+1lH+mnI="), 0).show();
                } else {
                    Toast.makeText(f41097, e2.toString(), 1).show();
                }
            }
        } else if (str.contains(m3527("99ei4uKKBoUJSsRHplIABg=="))) {
            try {
                if (str.contains(m3527("aBK2OxI211VfDrrmSw3Pfg=="))) {
                    Toast.makeText(f41097, str.substring(str.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")) + 2), 1).show();
                    str = str.substring(0, str.indexOf(m3527("aBK2OxI211VfDrrmSw3Pfg==")));
                }
                f41097.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("mqqwpa://im/chat?chat_type=wpa&uin=" + str.substring(4) + "&version=1&src_type=web")));
            } catch (Exception e3) {
                if (e3 instanceof ActivityNotFoundException) {
                    Toast.makeText(f41097, m3527("oEJ+jLBJm923j7SrewvVASgQo64qdqnwXdW+1lH+mnI="), 0).show();
                } else {
                    Toast.makeText(f41097, e3.toString(), 1).show();
                }
            }
        }
    }

    /* renamed from: ︁ */
    private static String m3525(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setConnectTimeout(20000);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (iPhone; U; CPU iPhone OS 4_0 like Mac OS X; en-us) AppleWebKit/532.9 (KHTML, like Gecko) Version/4.0.5 Mobile/8A293 Safari/6531.22.7");
        if (httpURLConnection.getResponseCode() != 200) {
            return "";
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return stringBuffer.toString();
            }
            stringBuffer.append(readLine);
        }
    }

    /* renamed from: 　︀ */
    private final String m3526(String str) {
        if (str != null) {
            try {
                if (!str.trim().isEmpty()) {
                    String str2 = "〈" + str + "〉";
                    String str3 = "〈/" + str + "〉";
                    String str4 = C5215.f41100;
                    return str4.substring(str2.length() + str4.indexOf(str2), C5215.f41100.indexOf(str3));
                }
            } catch (Exception e) {
                publishProgress(e);
                return "";
            }
        }
        return "";
    }

    /* renamed from: 　　 */
    private static String m3527(String str) {
        byte[] bArr = null;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec("qyma".toCharArray(), "$9s1{;1H".getBytes("UTF-8"), 5, 256)).getEncoded(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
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
