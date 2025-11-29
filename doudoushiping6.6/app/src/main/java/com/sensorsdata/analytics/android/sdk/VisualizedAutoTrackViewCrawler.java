package com.sensorsdata.analytics.android.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.sensorsdata.analytics.android.sdk.EditProtocol;
import com.sensorsdata.analytics.android.sdk.ResourceReader;
import com.sensorsdata.analytics.android.sdk.util.Base64Coder;
import com.sensorsdata.analytics.android.sdk.visual.SnapInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.URLDecoder;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
@TargetApi(16)
/* loaded from: classes4.dex */
public class VisualizedAutoTrackViewCrawler implements VTrack {
    private static final int MESSAGE_SEND_STATE_FOR_EDITING = 1;
    private static final String TAG = "SA.VisualizedAutoTrackViewCrawler";
    private final Activity mActivity;
    private String mAppVersion;
    private String mFeatureCode;
    private JSONObject mMessageObject;
    private final ViewCrawlerHandler mMessageThreadHandler;
    private String mPostUrl;
    private boolean mVisualizedAutoTrackRunning = false;
    private final EditState mEditState = new EditState();
    private final LifecycleCallbacks mLifecycleCallbacks = new LifecycleCallbacks();

    /* JADX INFO: Access modifiers changed from: package-private */
    public VisualizedAutoTrackViewCrawler(Activity activity, String str, String str2, String str3) {
        this.mActivity = activity;
        this.mFeatureCode = str2;
        this.mEditState.add(activity);
        try {
            this.mPostUrl = URLDecoder.decode(str3, "UTF-8");
            this.mMessageObject = new JSONObject("{\"type\":\"snapshot_request\",\"payload\":{\"config\":{\"classes\":[{\"name\":\"android.view.View\",\"properties\":[{\"name\":\"importantForAccessibility\",\"get\":{\"selector\":\"isImportantForAccessibility\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}},{\"name\":\"clickable\",\"get\":{\"selector\":\"isClickable\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}}]},{\"name\":\"android.widget.TextView\",\"properties\":[{\"name\":\"importantForAccessibility\",\"get\":{\"selector\":\"isImportantForAccessibility\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}},{\"name\":\"clickable\",\"get\":{\"selector\":\"isClickable\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}}]},{\"name\":\"android.widget.ImageView\",\"properties\":[{\"name\":\"importantForAccessibility\",\"get\":{\"selector\":\"isImportantForAccessibility\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}},{\"name\":\"clickable\",\"get\":{\"selector\":\"isClickable\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}}]}]}}}");
        } catch (Exception e) {
            SALog.printStackTrace(e);
            this.mMessageObject = null;
        }
        ((Application) this.mActivity.getApplicationContext()).registerActivityLifecycleCallbacks(this.mLifecycleCallbacks);
        try {
            this.mAppVersion = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            this.mAppVersion = "";
        }
        HandlerThread handlerThread = new HandlerThread(VisualizedAutoTrackViewCrawler.class.getCanonicalName(), 10);
        handlerThread.start();
        this.mMessageThreadHandler = new ViewCrawlerHandler(this.mActivity, handlerThread.getLooper(), str);
    }

    @Override // com.sensorsdata.analytics.android.sdk.VTrack
    public void startUpdates() {
        try {
            if (!TextUtils.isEmpty(this.mFeatureCode) && !TextUtils.isEmpty(this.mPostUrl)) {
                ((Application) this.mActivity.getApplicationContext()).registerActivityLifecycleCallbacks(this.mLifecycleCallbacks);
                this.mMessageThreadHandler.start();
                this.mMessageThreadHandler.sendMessage(this.mMessageThreadHandler.obtainMessage(1));
                this.mVisualizedAutoTrackRunning = true;
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void stopUpdates(boolean z) {
        if (z) {
            try {
                this.mFeatureCode = null;
                this.mPostUrl = null;
            } catch (Exception e) {
                SALog.printStackTrace(e);
                return;
            }
        }
        this.mMessageThreadHandler.removeMessages(1);
        ((Application) this.mActivity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.mLifecycleCallbacks);
        this.mVisualizedAutoTrackRunning = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isVisualizedAutoTrackRunning() {
        return this.mVisualizedAutoTrackRunning;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class LifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        private LifecycleCallbacks() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            VisualizedAutoTrackViewCrawler.this.mEditState.add(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            VisualizedAutoTrackViewCrawler.this.mEditState.remove(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class ViewCrawlerHandler extends Handler {
        private final EditProtocol mProtocol;
        private ViewSnapshot mSnapshot;
        private boolean mUseGzip;

        public void start() {
        }

        private ViewCrawlerHandler(Context context, Looper looper, String str) {
            super(looper);
            this.mSnapshot = null;
            this.mProtocol = new EditProtocol(new ResourceReader.Ids(str, context));
            this.mUseGzip = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                sendSnapshot(VisualizedAutoTrackViewCrawler.this.mMessageObject);
            }
        }

        private void sendSnapshot(JSONObject jSONObject) {
            SnapInfo snapInfo;
            long currentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("payload");
                if (jSONObject2.has("config")) {
                    this.mSnapshot = this.mProtocol.readSnapshotConfig(jSONObject2);
                }
                if (this.mSnapshot == null) {
                    SALog.m33168i(VisualizedAutoTrackViewCrawler.TAG, "Snapshot should be initialize at first calling.");
                    return;
                }
                if (jSONObject2.has("last_image_hash")) {
                    this.mSnapshot.updateLastImageHashArray(jSONObject2.getString("last_image_hash"));
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream);
                try {
                    try {
                        try {
                            outputStreamWriter.write("{");
                            outputStreamWriter.write("\"type\": \"snapshot_response\",");
                            outputStreamWriter.write("\"feature_code\": \"" + VisualizedAutoTrackViewCrawler.this.mFeatureCode + "\",");
                            outputStreamWriter.write("\"app_version\": \"" + VisualizedAutoTrackViewCrawler.this.mAppVersion + "\",");
                            outputStreamWriter.write("\"lib_version\": \"4.0.0\",");
                            outputStreamWriter.write("\"os\": \"Android\",");
                            outputStreamWriter.write("\"lib\": \"Android\",");
                            if (this.mUseGzip) {
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(byteArrayOutputStream2);
                                outputStreamWriter2.write("{\"activities\":");
                                outputStreamWriter2.flush();
                                snapInfo = this.mSnapshot.snapshots(VisualizedAutoTrackViewCrawler.this.mEditState, byteArrayOutputStream2);
                                outputStreamWriter2.write(",\"snapshot_time_millis\": ");
                                outputStreamWriter2.write(Long.toString(System.currentTimeMillis() - currentTimeMillis));
                                outputStreamWriter2.write(C2794j.f5766d);
                                outputStreamWriter2.flush();
                                byteArrayOutputStream2.close();
                                byte[] bytes = byteArrayOutputStream2.toString().getBytes();
                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream(bytes.length);
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream3);
                                gZIPOutputStream.write(bytes);
                                gZIPOutputStream.close();
                                byte[] byteArray = byteArrayOutputStream3.toByteArray();
                                byteArrayOutputStream3.close();
                                outputStreamWriter.write("\"gzip_payload\": \"" + new String(Base64Coder.encode(byteArray)) + "\"");
                            } else {
                                outputStreamWriter.write("\"payload\": {");
                                outputStreamWriter.write("\"activities\":");
                                outputStreamWriter.flush();
                                snapInfo = this.mSnapshot.snapshots(VisualizedAutoTrackViewCrawler.this.mEditState, byteArrayOutputStream);
                                outputStreamWriter.write(",\"snapshot_time_millis\": ");
                                outputStreamWriter.write(Long.toString(System.currentTimeMillis() - currentTimeMillis));
                                outputStreamWriter.write(C2794j.f5766d);
                            }
                            if (!TextUtils.isEmpty(snapInfo.screenName)) {
                                outputStreamWriter.write(",\"screen_name\": \"" + snapInfo.screenName + "\"");
                            }
                            if (!TextUtils.isEmpty(snapInfo.h5Url)) {
                                outputStreamWriter.write(",\"h5_url\": \"" + snapInfo.h5Url + "\"");
                            }
                            if (!TextUtils.isEmpty(snapInfo.h5Title)) {
                                outputStreamWriter.write(",\"h5_title\": \"" + snapInfo.h5Title + "\"");
                            }
                            if (!TextUtils.isEmpty(snapInfo.title)) {
                                outputStreamWriter.write(",\"title\": \"" + snapInfo.title + "\"");
                            }
                            outputStreamWriter.write(",\"is_webview\": " + snapInfo.isWebView);
                            outputStreamWriter.write(C2794j.f5766d);
                            outputStreamWriter.flush();
                            outputStreamWriter.close();
                        } catch (IOException e) {
                            SALog.m33167i(VisualizedAutoTrackViewCrawler.TAG, "Can't write snapshot request to server", e);
                            outputStreamWriter.close();
                        }
                    } catch (IOException e2) {
                        SALog.m33167i(VisualizedAutoTrackViewCrawler.TAG, "Can't close writer.", e2);
                    }
                    postSnapshot(byteArrayOutputStream);
                } catch (Throwable th) {
                    try {
                        outputStreamWriter.close();
                    } catch (IOException e3) {
                        SALog.m33167i(VisualizedAutoTrackViewCrawler.TAG, "Can't close writer.", e3);
                    }
                    throw th;
                }
            } catch (EditProtocol.BadInstructionsException e4) {
                SALog.m33167i(VisualizedAutoTrackViewCrawler.TAG, "VisualizedAutoTrack server sent malformed message with snapshot request", e4);
            } catch (JSONException e5) {
                SALog.m33167i(VisualizedAutoTrackViewCrawler.TAG, "Payload with snapshot config required with snapshot request", e5);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00d6  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00ec  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void postSnapshot(java.io.ByteArrayOutputStream r8) {
            /*
                r7 = this;
                java.lang.String r0 = "SA.VisualizedAutoTrackViewCrawler"
                java.lang.String r1 = "UTF-8"
                com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler r2 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.this
                java.lang.String r2 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.access$400(r2)
                boolean r2 = android.text.TextUtils.isEmpty(r2)
                if (r2 != 0) goto Lf1
                com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler r2 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.this
                java.lang.String r2 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.access$600(r2)
                boolean r2 = android.text.TextUtils.isEmpty(r2)
                if (r2 == 0) goto L1e
                goto Lf1
            L1e:
                r2 = 1
                java.net.URL r3 = new java.net.URL     // Catch: java.lang.Exception -> Lcf
                com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler r4 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.this     // Catch: java.lang.Exception -> Lcf
                java.lang.String r4 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.access$600(r4)     // Catch: java.lang.Exception -> Lcf
                r3.<init>(r4)     // Catch: java.lang.Exception -> Lcf
                java.net.URLConnection r3 = r3.openConnection()     // Catch: java.lang.Exception -> Lcf
                java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch: java.lang.Exception -> Lcf
                com.sensorsdata.analytics.android.sdk.SensorsDataAPI r4 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> Lcf
                javax.net.ssl.SSLSocketFactory r4 = r4.getSSLSocketFactory()     // Catch: java.lang.Exception -> Lcf
                if (r4 == 0) goto L4c
                boolean r4 = r3 instanceof javax.net.ssl.HttpsURLConnection     // Catch: java.lang.Exception -> Lcf
                if (r4 == 0) goto L4c
                r4 = r3
                javax.net.ssl.HttpsURLConnection r4 = (javax.net.ssl.HttpsURLConnection) r4     // Catch: java.lang.Exception -> Lcf
                com.sensorsdata.analytics.android.sdk.SensorsDataAPI r5 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> Lcf
                javax.net.ssl.SSLSocketFactory r5 = r5.getSSLSocketFactory()     // Catch: java.lang.Exception -> Lcf
                r4.setSSLSocketFactory(r5)     // Catch: java.lang.Exception -> Lcf
            L4c:
                r3.setDoOutput(r2)     // Catch: java.lang.Exception -> Lcf
                java.lang.String r4 = "POST"
                r3.setRequestMethod(r4)     // Catch: java.lang.Exception -> Lcf
                java.lang.String r4 = "Content-type"
                java.lang.String r5 = "text/plain"
                r3.setRequestProperty(r4, r5)     // Catch: java.lang.Exception -> Lcf
                java.io.OutputStream r4 = r3.getOutputStream()     // Catch: java.lang.Exception -> Lcf
                java.io.BufferedOutputStream r5 = new java.io.BufferedOutputStream     // Catch: java.lang.Exception -> Lcf
                r5.<init>(r4)     // Catch: java.lang.Exception -> Lcf
                java.lang.String r6 = r8.toString()     // Catch: java.lang.Exception -> Lcf
                byte[] r6 = r6.getBytes(r1)     // Catch: java.lang.Exception -> Lcf
                r5.write(r6)     // Catch: java.lang.Exception -> Lcf
                r5.flush()     // Catch: java.lang.Exception -> Lcf
                r5.close()     // Catch: java.lang.Exception -> Lcf
                r8.close()     // Catch: java.lang.Exception -> Lcf
                int r8 = r3.getResponseCode()     // Catch: java.lang.Exception -> Lcf
                java.io.InputStream r3 = r3.getInputStream()     // Catch: java.io.FileNotFoundException -> L81 java.lang.Exception -> Lcf
                goto L85
            L81:
                java.io.InputStream r3 = r3.getErrorStream()     // Catch: java.lang.Exception -> Lcf
            L85:
                byte[] r5 = r7.slurp(r3)     // Catch: java.lang.Exception -> Lcf
                r3.close()     // Catch: java.lang.Exception -> Lcf
                r4.close()     // Catch: java.lang.Exception -> Lcf
                java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> Lcf
                r3.<init>(r5, r1)     // Catch: java.lang.Exception -> Lcf
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lcf
                r1.<init>()     // Catch: java.lang.Exception -> Lcf
                java.lang.String r4 = "responseCode="
                r1.append(r4)     // Catch: java.lang.Exception -> Lcf
                r1.append(r8)     // Catch: java.lang.Exception -> Lcf
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lcf
                com.sensorsdata.analytics.android.sdk.SALog.m33168i(r0, r1)     // Catch: java.lang.Exception -> Lcf
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lcf
                r1.<init>()     // Catch: java.lang.Exception -> Lcf
                java.lang.String r4 = "response="
                r1.append(r4)     // Catch: java.lang.Exception -> Lcf
                r1.append(r3)     // Catch: java.lang.Exception -> Lcf
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lcf
                com.sensorsdata.analytics.android.sdk.SALog.m33168i(r0, r1)     // Catch: java.lang.Exception -> Lcf
                org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lcf
                r0.<init>(r3)     // Catch: java.lang.Exception -> Lcf
                r1 = 200(0xc8, float:2.8E-43)
                if (r8 != r1) goto Ld3
                java.lang.String r8 = "delay"
                int r8 = r0.getInt(r8)     // Catch: java.lang.Exception -> Lcf
                if (r8 >= 0) goto Ld3
                r8 = 0
                goto Ld4
            Lcf:
                r8 = move-exception
                com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r8)
            Ld3:
                r8 = 1
            Ld4:
                if (r8 == 0) goto Lec
                com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler r8 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.this
                com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler$ViewCrawlerHandler r8 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.access$700(r8)
                com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler r0 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.this
                com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler$ViewCrawlerHandler r0 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.access$700(r0)
                android.os.Message r0 = r0.obtainMessage(r2)
                r1 = 1000(0x3e8, double:4.94E-321)
                r8.sendMessageDelayed(r0, r1)
                goto Lf1
            Lec:
                com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler r8 = com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.this
                r8.stopUpdates(r2)
            Lf1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.VisualizedAutoTrackViewCrawler.ViewCrawlerHandler.postSnapshot(java.io.ByteArrayOutputStream):void");
        }

        private byte[] slurp(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr, 0, bArr.length);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        }
    }
}
