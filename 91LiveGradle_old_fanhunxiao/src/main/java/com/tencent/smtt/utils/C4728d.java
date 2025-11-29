package com.tencent.smtt.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.smtt.sdk.WebView;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.utils.d */
public class C4728d {

    /* renamed from: b */
    private static DexClassLoader f2751b;

    /* renamed from: c */
    private static Looper f2752c;

    /* renamed from: d */
    private static C4728d f2753d;

    /* renamed from: a */
    public String f2754a = "";

    /* renamed from: com.tencent.smtt.utils.d$a */
    public interface AbstractC4734a {
        /* renamed from: a */
        void mo52605a();

        /* renamed from: a */
        void mo52606a(int i);

        /* renamed from: a */
        void mo52607a(Throwable th);
    }

    private C4728d(Context context) {
        this.f2754a = context.getDir("debugtbs", 0).getAbsolutePath() + File.separator + "plugin";
    }

    /* renamed from: a */
    public static C4728d m3024a(Context context) {
        if (f2753d == null) {
            f2753d = new C4728d(context);
        }
        return f2753d;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m3025a(final String str, final AbstractC4734a aVar) {
        new Thread() {
            /* class com.tencent.smtt.utils.C4728d.C47332 */

            public void run() {
                Throwable th;
                OutputStream outputStream;
                Exception e;
                InputStream inputStream = null;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://soft.tbs.imtt.qq.com/17421/tbs_res_imtt_tbs_DebugPlugin_DebugPlugin.tbs").openConnection();
                    int contentLength = httpURLConnection.getContentLength();
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.connect();
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        FileOutputStream d = FileUtil.m2961d(new File(str));
                        byte[] bArr = new byte[8192];
                        int i = 0;
                        while (true) {
                            int read = inputStream2.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            i += read;
                            d.write(bArr, 0, read);
                            aVar.mo52606a((i * 100) / contentLength);
                        }
                        aVar.mo52605a();
                        try {
                            inputStream2.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        try {
                            d.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    } catch (Exception e4) {
                        e = e4;
                        outputStream = null;
                        inputStream = inputStream2;
                        try {
                            e.printStackTrace();
                            aVar.mo52607a(e);
                            try {
                                inputStream.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                            outputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                inputStream.close();
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                            try {
                                outputStream.close();
                            } catch (Exception e7) {
                                e7.printStackTrace();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        outputStream = null;
                        inputStream = inputStream2;
                        inputStream.close();
                        outputStream.close();
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    outputStream = null;
                    e.printStackTrace();
                    aVar.mo52607a(e);
                    inputStream.close();
                    outputStream.close();
                } catch (Throwable th4) {
                    th = th4;
                    outputStream = null;
                    inputStream.close();
                    outputStream.close();
                    throw th;
                }
            }
        }.start();
    }

    /* renamed from: a */
    public void mo52603a(final String str, final WebView webView, final Context context) {
        final RelativeLayout relativeLayout = new RelativeLayout(context);
        final TextView textView = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        textView.setText("加载中，请稍后...");
        relativeLayout.addView(textView, layoutParams);
        webView.addView(relativeLayout, new FrameLayout.LayoutParams(-1, -1));
        String str2 = this.f2754a + File.separator + "DebugPlugin.tbs";
        FileUtil.m2954b(new File(str2));
        m3025a(str2, new AbstractC4734a() {
            /* class com.tencent.smtt.utils.C4728d.C47291 */

            @Override // com.tencent.smtt.utils.C4728d.AbstractC4734a
            /* renamed from: a */
            public void mo52605a() {
                webView.post(new Runnable() {
                    /* class com.tencent.smtt.utils.C4728d.C47291.RunnableC47301 */

                    public void run() {
                        Toast.makeText(context, "下载成功", 0).show();
                        relativeLayout.setVisibility(4);
                        C47291 r0 = C47291.this;
                        C4728d.this.mo52604a(str, webView, context, C4728d.f2752c);
                    }
                });
            }

            @Override // com.tencent.smtt.utils.C4728d.AbstractC4734a
            /* renamed from: a */
            public void mo52606a(final int i) {
                webView.post(new Runnable() {
                    /* class com.tencent.smtt.utils.C4728d.C47291.RunnableC47312 */

                    public void run() {
                        TextView textView = textView;
                        textView.setText("已下载" + i + "%");
                    }
                });
            }

            @Override // com.tencent.smtt.utils.C4728d.AbstractC4734a
            /* renamed from: a */
            public void mo52607a(Throwable th) {
                webView.post(new Runnable() {
                    /* class com.tencent.smtt.utils.C4728d.C47291.RunnableC47323 */

                    public void run() {
                        Toast.makeText(context, "下载失败，请检查网络", 0).show();
                    }
                });
            }
        });
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void mo52604a(String str, WebView webView, Context context, Looper looper) {
        TbsLog.m2975i("debugtbs", "showPluginView -- url: " + str + "; webview: " + webView + "; context: " + context);
        String str2 = this.f2754a + File.separator + "DebugPlugin.apk";
        File file = new File(this.f2754a + File.separator + "DebugPlugin.tbs");
        File file2 = new File(str2);
        f2752c = looper;
        if (file.exists()) {
            file2.delete();
            file.renameTo(file2);
        }
        if (!file2.exists()) {
            TbsLog.m2975i("debugtbs", "showPluginView - going to download plugin...");
            mo52603a(str, webView, context);
            return;
        }
        try {
            String a = C4726b.m2999a(context, true, new File(str2));
            if (!"308203773082025fa003020102020448bb959d300d06092a864886f70d01010b0500306b310b300906035504061302636e31123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e3110300e060355040a130754656e63656e74310c300a060355040b13034d4947311530130603550403130c4d696e676875204875616e673020170d3136303532313039353730335a180f32303731303232323039353730335a306b310b300906035504061302636e31123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e3110300e060355040a130754656e63656e74310c300a060355040b13034d4947311530130603550403130c4d696e676875204875616e6730820122300d06092a864886f70d01010105000382010f003082010a02820101008c58deabefe95f699c6322f9a75620873b490d26520c7267eb8382a91da625a5876b2bd617116eb40b371c4f88c988c1ba73052caaa9964873c94b7755c3429fca47a6677229fb2e72908d3b17df82f1ebe70447b94c1e5b0a763dad8948312180322657325306f01e423e0409ef3a59e5c0e0b9c765a2322699a2dec2d4dbe58ec15f41752516192169d9596169f5bf08eaf8aab9893240ad679e82fc92b97d2ae98b28021dc5a752f0a69437ea603c541e6753cea52dbc8e8043fe21fd5da46066c92e0714905dfad3116f35aca52b13871c57481459aa4ca255a6482ba972bd17af90d0d2c21a57ef65376bbd4ce7078e6047060640669f3867fdc69fbb750203010001a321301f301d0603551d0e0416041450fb9b6362e829797b1b29ca55e6d5e082e93ff3300d06092a864886f70d01010b050003820101004952ffbfba7c00ee9b84f44b05ec62bc2400dc769fb2e83f80395e3fbb54e44d56e16527413d144f42bf8f21fa443bc42a7a732de9d5124df906c6d728e75ca94eefc918080876bd3ce6cb5f7f2d9cc8d8e708033afc1295c7f347fb2d2098be2e4a79220e9552171d5b5f8f59cff4c6478cc41dce24cbe942305757488d37659d3265838ee54ebe44fccbd1bec93d809f950034f5ef292f20179554d22f5856c03b4d44997fcb9b3579e16a49218fce0e2e6bfe1fd4aa0ab39f548344c244c171c203baff1a730883aaf4506b6865a45c3c9aba40c6326d4152b6ce09cc058864bec1d6422e83dad9496b83fb252b4bfb30d3a6badf996099793e11f9af618d".equals(a)) {
                TbsLog.m2973e("debugtbs", "verifyPlugin apk: " + str2 + " signature failed - sig: " + a);
                Toast.makeText(context, "插件校验失败，请重试", 0).show();
                file.delete();
                file2.delete();
                return;
            }
            String str3 = this.f2754a + File.separator + "opt";
            File file3 = new File(str3);
            if (!file3.exists()) {
                file3.mkdirs();
            }
            if (f2751b == null) {
                f2751b = new DexClassLoader(str2, str3, null, context.getClassLoader());
            }
            HashMap hashMap = new HashMap();
            hashMap.put("url", str);
            hashMap.put("tbs_version", "" + WebView.getTbsSDKVersion(context));
            hashMap.put("tbs_core_version", "" + WebView.getTbsCoreVersion(context));
            if (f2752c != null) {
                hashMap.put("looper", looper);
            }
            Object newInstance = f2751b.loadClass("com.tencent.tbs.debug.plugin.DebugView").getConstructor(Context.class, Map.class).newInstance(context, hashMap);
            if (newInstance instanceof FrameLayout) {
                FrameLayout frameLayout = (FrameLayout) newInstance;
                webView.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                TbsLog.m2975i("debugtbs", "show " + frameLayout + " successful in " + webView);
                return;
            }
            TbsLog.m2973e("debugtbs", "get debugview failure: " + newInstance);
        } catch (Exception e) {
            FileUtil.m2954b(file2);
            e.printStackTrace();
        }
    }
}
