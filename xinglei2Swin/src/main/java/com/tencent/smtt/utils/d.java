package com.tencent.smtt.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.smtt.sdk.WebView;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class d {
    private static DexClassLoader b;
    private static Looper c;
    private static d d;
    public String a = "";

    public interface a {
        void a();

        void a(int i);

        void a(Throwable th);
    }

    private d(Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.getDir("debugtbs", 0).getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("plugin");
        this.a = stringBuilder.toString();
    }

    public static d a(Context context) {
        if (d == null) {
            d = new d(context);
        }
        return d;
    }

    @SuppressLint({"NewApi"})
    public static void a(final String str, final a aVar) {
        new Thread() {
            public void run() {
                Throwable e;
                InputStream inputStream;
                OutputStream outputStream;
                InputStream inputStream2 = null;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://soft.tbs.imtt.qq.com/17421/tbs_res_imtt_tbs_DebugPlugin_DebugPlugin.tbs").openConnection();
                    int contentLength = httpURLConnection.getContentLength();
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.connect();
                    InputStream inputStream3 = httpURLConnection.getInputStream();
                    try {
                        OutputStream d = FileUtil.d(new File(str));
                        byte[] bArr = new byte[8192];
                        int i = 0;
                        while (true) {
                            int read = inputStream3.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            i += read;
                            d.write(bArr, 0, read);
                            aVar.a((i * 100) / contentLength);
                        }
                        aVar.a();
                        try {
                            inputStream3.close();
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
                        inputStream = inputStream3;
                        outputStream = null;
                        inputStream2 = inputStream;
                        try {
                            e.printStackTrace();
                            aVar.a(e);
                            try {
                                inputStream2.close();
                            } catch (Exception e32) {
                                e32.printStackTrace();
                            }
                            outputStream.close();
                        } catch (Throwable th) {
                            e = th;
                            try {
                                inputStream2.close();
                            } catch (Exception e322) {
                                e322.printStackTrace();
                            }
                            try {
                                outputStream.close();
                            } catch (Exception e3222) {
                                e3222.printStackTrace();
                            }
                            throw e;
                        }
                    } catch (Throwable th2) {
                        e = th2;
                        inputStream = inputStream3;
                        outputStream = null;
                        inputStream2 = inputStream;
                        inputStream2.close();
                        outputStream.close();
                        throw e;
                    }
                } catch (Exception e5) {
                    e = e5;
                    outputStream = null;
                    e.printStackTrace();
                    aVar.a(e);
                    inputStream2.close();
                    outputStream.close();
                } catch (Throwable th3) {
                    e = th3;
                    outputStream = null;
                    inputStream2.close();
                    outputStream.close();
                    throw e;
                }
            }
        }.start();
    }

    public void a(String str, WebView webView, Context context) {
        final View relativeLayout = new RelativeLayout(context);
        final View textView = new TextView(context);
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        textView.setText("加载中，请稍后...");
        relativeLayout.addView(textView, layoutParams);
        webView.addView(relativeLayout, new FrameLayout.LayoutParams(-1, -1));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.a);
        stringBuilder.append(File.separator);
        stringBuilder.append("DebugPlugin.tbs");
        String stringBuilder2 = stringBuilder.toString();
        FileUtil.b(new File(stringBuilder2));
        final WebView webView2 = webView;
        final Context context2 = context;
        final String str2 = str;
        a(stringBuilder2, new a(this) {
            final /* synthetic */ d f;

            public void a() {
                webView2.post(new Runnable(this) {
                    final /* synthetic */ AnonymousClass1 a;

                    {
                        this.a = r1;
                    }

                    public void run() {
                        Toast.makeText(context2, "下载成功", 0).show();
                        relativeLayout.setVisibility(4);
                        AnonymousClass1 anonymousClass1 = this.a;
                        anonymousClass1.f.a(str2, webView2, context2, d.c);
                    }
                });
            }

            public void a(final int i) {
                webView2.post(new Runnable(this) {
                    final /* synthetic */ AnonymousClass1 b;

                    public void run() {
                        TextView textView = textView;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("已下载");
                        stringBuilder.append(i);
                        stringBuilder.append("%");
                        textView.setText(stringBuilder.toString());
                    }
                });
            }

            public void a(Throwable th) {
                webView2.post(new Runnable(this) {
                    final /* synthetic */ AnonymousClass1 a;

                    {
                        this.a = r1;
                    }

                    public void run() {
                        Toast.makeText(context2, "下载失败，请检查网络", 0).show();
                    }
                });
            }
        });
    }

    @SuppressLint({"NewApi"})
    public void a(String str, WebView webView, Context context, Looper looper) {
        String str2 = "";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("showPluginView -- url: ");
        stringBuilder.append(str);
        stringBuilder.append("; webview: ");
        stringBuilder.append(webView);
        stringBuilder.append("; context: ");
        stringBuilder.append(context);
        String str3 = "debugtbs";
        TbsLog.i(str3, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.a);
        stringBuilder.append(File.separator);
        stringBuilder.append("DebugPlugin.tbs");
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.a);
        stringBuilder3.append(File.separator);
        stringBuilder3.append("DebugPlugin.apk");
        String stringBuilder4 = stringBuilder3.toString();
        File file = new File(stringBuilder2);
        File file2 = new File(stringBuilder4);
        c = looper;
        if (file.exists()) {
            file2.delete();
            file.renameTo(file2);
        }
        if (file2.exists()) {
            try {
                String a = b.a(context, true, new File(stringBuilder4));
                if ("308203773082025fa003020102020448bb959d300d06092a864886f70d01010b0500306b310b300906035504061302636e31123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e3110300e060355040a130754656e63656e74310c300a060355040b13034d4947311530130603550403130c4d696e676875204875616e673020170d3136303532313039353730335a180f32303731303232323039353730335a306b310b300906035504061302636e31123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e3110300e060355040a130754656e63656e74310c300a060355040b13034d4947311530130603550403130c4d696e676875204875616e6730820122300d06092a864886f70d01010105000382010f003082010a02820101008c58deabefe95f699c6322f9a75620873b490d26520c7267eb8382a91da625a5876b2bd617116eb40b371c4f88c988c1ba73052caaa9964873c94b7755c3429fca47a6677229fb2e72908d3b17df82f1ebe70447b94c1e5b0a763dad8948312180322657325306f01e423e0409ef3a59e5c0e0b9c765a2322699a2dec2d4dbe58ec15f41752516192169d9596169f5bf08eaf8aab9893240ad679e82fc92b97d2ae98b28021dc5a752f0a69437ea603c541e6753cea52dbc8e8043fe21fd5da46066c92e0714905dfad3116f35aca52b13871c57481459aa4ca255a6482ba972bd17af90d0d2c21a57ef65376bbd4ce7078e6047060640669f3867fdc69fbb750203010001a321301f301d0603551d0e0416041450fb9b6362e829797b1b29ca55e6d5e082e93ff3300d06092a864886f70d01010b050003820101004952ffbfba7c00ee9b84f44b05ec62bc2400dc769fb2e83f80395e3fbb54e44d56e16527413d144f42bf8f21fa443bc42a7a732de9d5124df906c6d728e75ca94eefc918080876bd3ce6cb5f7f2d9cc8d8e708033afc1295c7f347fb2d2098be2e4a79220e9552171d5b5f8f59cff4c6478cc41dce24cbe942305757488d37659d3265838ee54ebe44fccbd1bec93d809f950034f5ef292f20179554d22f5856c03b4d44997fcb9b3579e16a49218fce0e2e6bfe1fd4aa0ab39f548344c244c171c203baff1a730883aaf4506b6865a45c3c9aba40c6326d4152b6ce09cc058864bec1d6422e83dad9496b83fb252b4bfb30d3a6badf996099793e11f9af618d".equals(a)) {
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append(this.a);
                    stringBuilder5.append(File.separator);
                    stringBuilder5.append("opt");
                    String stringBuilder6 = stringBuilder5.toString();
                    File file3 = new File(stringBuilder6);
                    if (!file3.exists()) {
                        file3.mkdirs();
                    }
                    if (b == null) {
                        b = new DexClassLoader(stringBuilder4, stringBuilder6, null, context.getClassLoader());
                    }
                    Map hashMap = new HashMap();
                    hashMap.put("url", str);
                    stringBuilder5 = new StringBuilder();
                    stringBuilder5.append(str2);
                    stringBuilder5.append(WebView.getTbsSDKVersion(context));
                    hashMap.put("tbs_version", stringBuilder5.toString());
                    stringBuilder5 = new StringBuilder();
                    stringBuilder5.append(str2);
                    stringBuilder5.append(WebView.getTbsCoreVersion(context));
                    hashMap.put("tbs_core_version", stringBuilder5.toString());
                    if (c != null) {
                        hashMap.put("looper", looper);
                    }
                    Object newInstance = b.loadClass("com.tencent.tbs.debug.plugin.DebugView").getConstructor(new Class[]{Context.class, Map.class}).newInstance(new Object[]{context, hashMap});
                    if (newInstance instanceof FrameLayout) {
                        FrameLayout frameLayout = (FrameLayout) newInstance;
                        webView.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                        StringBuilder stringBuilder7 = new StringBuilder();
                        stringBuilder7.append("show ");
                        stringBuilder7.append(frameLayout);
                        stringBuilder7.append(" successful in ");
                        stringBuilder7.append(webView);
                        TbsLog.i(str3, stringBuilder7.toString());
                    } else {
                        StringBuilder stringBuilder8 = new StringBuilder();
                        stringBuilder8.append("get debugview failure: ");
                        stringBuilder8.append(newInstance);
                        TbsLog.e(str3, stringBuilder8.toString());
                    }
                    return;
                }
                StringBuilder stringBuilder9 = new StringBuilder();
                stringBuilder9.append("verifyPlugin apk: ");
                stringBuilder9.append(stringBuilder4);
                stringBuilder9.append(" signature failed - sig: ");
                stringBuilder9.append(a);
                TbsLog.e(str3, stringBuilder9.toString());
                Toast.makeText(context, "插件校验失败，请重试", 0).show();
                file.delete();
                file2.delete();
            } catch (Exception e) {
                FileUtil.b(file2);
                e.printStackTrace();
            }
        } else {
            TbsLog.i(str3, "showPluginView - going to download plugin...");
            a(str, webView, context);
        }
    }
}
