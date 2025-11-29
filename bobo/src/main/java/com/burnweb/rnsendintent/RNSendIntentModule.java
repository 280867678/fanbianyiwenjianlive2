package com.burnweb.rnsendintent;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.CalendarContract;
import android.support.v4.content.FileProvider;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.iceteck.silicompressorr.FileUtils;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import com.microsoft.appcenter.ingestion.models.properties.DoubleTypedProperty;
import com.microsoft.appcenter.ingestion.models.properties.LongTypedProperty;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.sdk.WebView;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

public class RNSendIntentModule extends ReactContextBaseJavaModule {
    private static final String TAG = "RNSendIntentModule";
    private static final String TEXT_HTML = "text/html";
    private static final String TEXT_PLAIN = "text/plain";
    private static final String[] VALID_RECURRENCE = {"DAILY", "WEEKLY", "MONTHLY", "YEARLY"};
    private ReactApplicationContext reactContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "SendIntentAndroid";
    }

    public RNSendIntentModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("TEXT_PLAIN", "text/plain");
        hashMap.put("TEXT_HTML", "text/html");
        return hashMap;
    }

    @ReactMethod
    public void getVoiceMailNumber(Promise promise) {
        promise.resolve(((TelephonyManager) this.reactContext.getSystemService("phone")).getVoiceMailNumber());
    }

    @ReactMethod
    public void getPhoneNumber(Promise promise) {
        promise.resolve(((TelephonyManager) this.reactContext.getSystemService("phone")).getLine1Number());
    }

    private Intent getSendIntent(String str, String str2) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType(str2);
        intent.addFlags(268435456);
        return intent;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0220, code lost:
        if (r14.equals("byte") != false) goto L_0x0234;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d5, code lost:
        if (r14.equals("byte") != false) goto L_0x00e9;
     */
    private boolean parseExtras(ReadableMap readableMap, Intent intent) {
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            int i = AnonymousClass4.$SwitchMap$com$facebook$react$bridge$ReadableType[readableMap.getType(nextKey).ordinal()];
            if (i != 1) {
                char c = 2;
                if (i == 2) {
                    ReadableMap map = readableMap.getMap(nextKey);
                    if (!map.hasKey("type")) {
                        return false;
                    }
                    String lowerCase = map.getString("type").toLowerCase();
                    switch (lowerCase.hashCode()) {
                        case -1325958191:
                            if (lowerCase.equals(DoubleTypedProperty.TYPE)) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case 104431:
                            if (lowerCase.equals("int")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3039496:
                            break;
                        case 3052374:
                            if (lowerCase.equals("char")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3327612:
                            if (lowerCase.equals(LongTypedProperty.TYPE)) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 97526364:
                            if (lowerCase.equals("float")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case 109413500:
                            if (lowerCase.equals("short")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            intent.putExtra(nextKey, map.getInt(CommonProperties.VALUE));
                            continue;
                        case 1:
                            intent.putExtra(nextKey, (short) map.getInt(CommonProperties.VALUE));
                            continue;
                        case 2:
                            intent.putExtra(nextKey, (byte) map.getInt(CommonProperties.VALUE));
                            continue;
                        case 3:
                            intent.putExtra(nextKey, (char) map.getInt(CommonProperties.VALUE));
                            continue;
                        case 4:
                            intent.putExtra(nextKey, (long) map.getDouble(CommonProperties.VALUE));
                            continue;
                        case 5:
                            intent.putExtra(nextKey, (float) map.getDouble(CommonProperties.VALUE));
                            continue;
                        case 6:
                            intent.putExtra(nextKey, map.getDouble(CommonProperties.VALUE));
                            continue;
                    }
                } else if (i == 3) {
                    intent.putExtra(nextKey, readableMap.getDouble(nextKey));
                } else if (i == 4) {
                    intent.putExtra(nextKey, readableMap.getString(nextKey));
                } else if (i != 5) {
                    continue;
                } else {
                    ReadableArray array = readableMap.getArray(nextKey);
                    if (array.size() == 0) {
                        return false;
                    }
                    int i2 = AnonymousClass4.$SwitchMap$com$facebook$react$bridge$ReadableType[array.getType(0).ordinal()];
                    if (i2 == 1) {
                        boolean[] zArr = new boolean[array.size()];
                        for (int i3 = 0; i3 < array.size(); i3++) {
                            zArr[i3] = array.getBoolean(i3);
                        }
                        intent.putExtra(nextKey, zArr);
                    } else if (i2 == 2) {
                        ReadableMap map2 = readableMap.getMap(nextKey);
                        if (!map2.hasKey("type")) {
                            return false;
                        }
                        String lowerCase2 = map2.getString("type").toLowerCase();
                        switch (lowerCase2.hashCode()) {
                            case -1325958191:
                                if (lowerCase2.equals(DoubleTypedProperty.TYPE)) {
                                    c = 6;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 104431:
                                if (lowerCase2.equals("int")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 3039496:
                                break;
                            case 3052374:
                                if (lowerCase2.equals("char")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 3327612:
                                if (lowerCase2.equals(LongTypedProperty.TYPE)) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 97526364:
                                if (lowerCase2.equals("float")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 109413500:
                                if (lowerCase2.equals("short")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                                int[] iArr = new int[array.size()];
                                for (int i4 = 0; i4 < array.size(); i4++) {
                                    iArr[i4] = array.getInt(i4);
                                }
                                intent.putExtra(nextKey, iArr);
                                continue;
                            case 1:
                                short[] sArr = new short[array.size()];
                                for (int i5 = 0; i5 < array.size(); i5++) {
                                    sArr[i5] = (short) array.getInt(i5);
                                }
                                intent.putExtra(nextKey, sArr);
                                continue;
                            case 2:
                                byte[] bArr = new byte[array.size()];
                                for (int i6 = 0; i6 < array.size(); i6++) {
                                    bArr[i6] = (byte) array.getInt(i6);
                                }
                                intent.putExtra(nextKey, bArr);
                                continue;
                            case 3:
                                char[] cArr = new char[array.size()];
                                for (int i7 = 0; i7 < array.size(); i7++) {
                                    cArr[i7] = (char) array.getInt(i7);
                                }
                                intent.putExtra(nextKey, cArr);
                                continue;
                            case 4:
                                long[] jArr = new long[array.size()];
                                for (int i8 = 0; i8 < array.size(); i8++) {
                                    jArr[i8] = (long) array.getInt(i8);
                                }
                                intent.putExtra(nextKey, jArr);
                                continue;
                            case 5:
                                float[] fArr = new float[array.size()];
                                for (int i9 = 0; i9 < array.size(); i9++) {
                                    fArr[i9] = (float) array.getDouble(i9);
                                }
                                intent.putExtra(nextKey, fArr);
                                continue;
                            case 6:
                                double[] dArr = new double[array.size()];
                                for (int i10 = 0; i10 < array.size(); i10++) {
                                    dArr[i10] = array.getDouble(i10);
                                }
                                intent.putExtra(nextKey, dArr);
                                continue;
                        }
                    } else if (i2 == 3) {
                        double[] dArr2 = new double[array.size()];
                        for (int i11 = 0; i11 < array.size(); i11++) {
                            dArr2[i11] = array.getDouble(i11);
                        }
                        intent.putExtra(nextKey, dArr2);
                    } else if (i2 == 4) {
                        String[] strArr = new String[array.size()];
                        for (int i12 = 0; i12 < array.size(); i12++) {
                            strArr[i12] = array.getString(i12);
                        }
                        intent.putExtra(nextKey, strArr);
                    }
                }
            } else {
                intent.putExtra(nextKey, readableMap.getBoolean(nextKey));
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.burnweb.rnsendintent.RNSendIntentModule$4  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$react$bridge$ReadableType = new int[ReadableType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0035 */
        static {
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Boolean.ordinal()] = 1;
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Map.ordinal()] = 2;
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Number.ordinal()] = 3;
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.String.ordinal()] = 4;
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Array.ordinal()] = 5;
        }
    }

    @ReactMethod
    public void openCamera() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.addFlags(268435456);
        if (intent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(intent);
        }
    }

    @ReactMethod
    public void sendPhoneCall(String str, Boolean bool) {
        Intent intent = new Intent("android.intent.action.CALL", Uri.parse(WebView.SCHEME_TEL + str.replaceAll("#", "%23").trim()));
        intent.addFlags(268435456);
        if (bool.booleanValue()) {
            intent.setPackage("com.android.server.telecom");
        }
        if (intent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            try {
                this.reactContext.startActivity(intent);
            } catch (SecurityException e) {
                Log.d(TAG, e.getMessage());
                sendPhoneDial(str, bool);
            }
        }
    }

    @ReactMethod
    public void sendPhoneDial(String str, Boolean bool) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(WebView.SCHEME_TEL + str.trim()));
        intent.addFlags(268435456);
        if (bool.booleanValue()) {
            intent.setPackage("com.android.server.telecom");
        }
        if (intent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(intent);
        }
    }

    @ReactMethod
    public void sendSms(String str, String str2) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("sms:" + str.trim()));
        intent.addFlags(268435456);
        if (str2 != null) {
            intent.putExtra("sms_body", str2);
        }
        if (intent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(intent);
        }
    }

    @ReactMethod
    public void sendMail(String str, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(WebView.SCHEME_MAILTO + Uri.encode(str) + "?body=" + Uri.encode(str3) + "&subject=" + Uri.encode(str2)));
        intent.addFlags(268435456);
        if (intent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(intent);
        }
    }

    @ReactMethod
    public void sendText(String str, String str2) {
        final Intent sendIntent = getSendIntent(str, str2);
        if (sendIntent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.runOnUiQueueThread(new Runnable() {
                /* class com.burnweb.rnsendintent.RNSendIntentModule.AnonymousClass1 */

                public void run() {
                    RNSendIntentModule.this.reactContext.startActivity(sendIntent);
                }
            });
        }
    }

    @ReactMethod
    public void sendTextWithTitle(final String str, String str2, String str3) {
        final Intent sendIntent = getSendIntent(str2, str3);
        if (sendIntent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.runOnUiQueueThread(new Runnable() {
                /* class com.burnweb.rnsendintent.RNSendIntentModule.AnonymousClass2 */

                public void run() {
                    Intent createChooser = Intent.createChooser(sendIntent, str);
                    createChooser.addFlags(268435456);
                    RNSendIntentModule.this.reactContext.startActivity(createChooser);
                }
            });
        }
    }

    @ReactMethod
    public void addCalendarEvent(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool) {
        Calendar instance = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT_2);
        try {
            instance.setTime(simpleDateFormat.parse(str3));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Calendar instance2 = Calendar.getInstance();
        try {
            instance2.setTime(simpleDateFormat.parse(str4));
        } catch (ParseException e2) {
            e2.printStackTrace();
        }
        Intent putExtra = new Intent("android.intent.action.INSERT").addFlags(268435456).setData(CalendarContract.Events.CONTENT_URI).putExtra("beginTime", instance.getTimeInMillis()).putExtra("endTime", instance2.getTimeInMillis()).putExtra("allDay", bool).putExtra("title", str).putExtra("description", str2).putExtra("eventLocation", str6);
        if (Arrays.asList(VALID_RECURRENCE).contains(str5.toUpperCase())) {
            putExtra.putExtra("rrule", "FREQ=" + str5.toUpperCase());
        }
        if (putExtra.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(putExtra);
        }
    }

    @ReactMethod
    public void isAppInstalled(String str, Promise promise) {
        if (this.reactContext.getPackageManager().getLaunchIntentForPackage(str) == null) {
            promise.resolve(false);
        } else {
            promise.resolve(true);
        }
    }

    @ReactMethod
    public void installRemoteApp(String str, String str2, final Promise promise) {
        final File file = new File(this.reactContext.getExternalFilesDir(null), str2);
        new OkHttpClient().newCall(new Request.Builder().url(str).build()).enqueue(new Callback() {
            /* class com.burnweb.rnsendintent.RNSendIntentModule.AnonymousClass3 */

            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                iOException.printStackTrace();
                promise.resolve(false);
            }

            private void saveFile(ResponseBody responseBody) throws IOException, FileNotFoundException {
                BufferedSource source = responseBody.source();
                BufferedSink buffer = Okio.buffer(Okio.sink(file));
                buffer.writeAll(source);
                buffer.flush();
                buffer.close();
                source.close();
            }

            /* JADX WARNING: Code restructure failed: missing block: B:11:0x004b, code lost:
                r1 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:15:0x004f, code lost:
                if (r5 != null) goto L_0x0051;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:16:0x0051, code lost:
                if (r6 != null) goto L_0x0053;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
                r5.close();
             */
            /* JADX WARNING: Code restructure failed: missing block: B:19:0x0057, code lost:
                r5 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:20:0x0058, code lost:
                r6.addSuppressed(r5);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:21:0x005c, code lost:
                r5.close();
             */
            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                if (!response.isSuccessful()) {
                    promise.resolve(false);
                    return;
                }
                try {
                    ResponseBody body = response.body();
                    saveFile(body);
                    Intent dataAndType = new Intent("android.intent.action.VIEW").setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
                    dataAndType.setFlags(268435457);
                    RNSendIntentModule.this.reactContext.startActivity(dataAndType);
                    promise.resolve(true);
                    if (body != null) {
                        body.close();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    promise.resolve(false);
                    return;
                }
                throw th;
            }
        });
    }

    @ReactMethod
    public void openApp(String str, ReadableMap readableMap, Promise promise) {
        Intent launchIntentForPackage = this.reactContext.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            promise.resolve(false);
        } else if (!parseExtras(readableMap, launchIntentForPackage)) {
            promise.resolve(false);
        } else {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
            this.reactContext.startActivity(launchIntentForPackage);
            promise.resolve(true);
        }
    }

    @ReactMethod
    public void openCalendar() {
        new ComponentName("com.android.calendar", "com.android.calendar.LaunchActivity");
        Intent type = new Intent().addFlags(268435456).setType("vnd.android.cursor.item/event");
        if (type.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(type);
        }
    }

    @ReactMethod
    public void openChooserWithOptions(ReadableMap readableMap, String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        if (readableMap.hasKey("subject")) {
            intent.putExtra("android.intent.extra.SUBJECT", readableMap.getString("subject"));
        }
        if (readableMap.hasKey("text")) {
            intent.putExtra("android.intent.extra.TEXT", readableMap.getString("text"));
        }
        if (readableMap.hasKey("imageUrl")) {
            intent.putExtra("android.intent.extra.STREAM", Uri.parse(readableMap.getString("imageUrl")));
            intent.setType(FileUtils.MIME_TYPE_IMAGE);
        } else if (readableMap.hasKey("videoUrl")) {
            Uri fromFile = Uri.fromFile(new File(readableMap.getString("videoUrl")));
            if (!readableMap.hasKey("subject")) {
                intent.putExtra("android.intent.extra.SUBJECT", "Untitled_Video");
            }
            intent.putExtra("android.intent.extra.STREAM", fromFile);
            intent.setType(FileUtils.MIME_TYPE_VIDEO);
        } else {
            intent.setType("text/plain");
        }
        intent.addFlags(268435456);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.startActivity(Intent.createChooser(intent, str));
        }
    }

    @ReactMethod
    public void openChooserWithMultipleOptions(ReadableArray readableArray, String str) {
        readableArray.toArrayList();
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        ArrayList arrayList = new ArrayList();
        String str2 = "android.intent.extra.TEXT";
        for (int i = 0; i < readableArray.size(); i++) {
            ReadableMap map = readableArray.getMap(i);
            if (map.hasKey("subject")) {
                intent.putExtra("android.intent.extra.SUBJECT", map.getString("subject"));
            }
            if (map.hasKey("text")) {
                intent.putExtra("android.intent.extra.TEXT", map.getString("text"));
            }
            if (map.hasKey("imageUrl")) {
                arrayList.add(Uri.parse(map.getString("imageUrl")));
                intent.setType(FileUtils.MIME_TYPE_IMAGE);
            } else if (map.hasKey("videoUrl")) {
                Uri fromFile = Uri.fromFile(new File(map.getString("videoUrl")));
                if (!map.hasKey("subject")) {
                    intent.putExtra("android.intent.extra.SUBJECT", "Untitled_Video");
                }
                arrayList.add(fromFile);
                intent.setType(FileUtils.MIME_TYPE_VIDEO);
            } else {
                intent.setType("text/plain");
            }
            str2 = "android.intent.extra.STREAM";
        }
        intent.putExtra(str2, arrayList);
        intent.addFlags(268435456);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.startActivity(Intent.createChooser(intent, str));
        }
    }

    @ReactMethod
    public void openAppWithData(String str, String str2, String str3, ReadableMap readableMap, Promise promise) {
        Uri parse = Uri.parse(str2);
        Intent intent = new Intent("android.intent.action.VIEW");
        if (str3 != null) {
            intent.setDataAndType(parse, str3);
        } else {
            intent.setData(parse);
        }
        intent.setPackage(str);
        if (!parseExtras(readableMap, intent)) {
            promise.resolve(false);
            return;
        }
        intent.addFlags(268435456);
        this.reactContext.startActivity(intent);
        promise.resolve(true);
    }

    @ReactMethod
    public void openMaps(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(WebView.SCHEME_GEO + str));
        intent.addFlags(268435456);
        if (intent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(intent);
        }
    }

    @ReactMethod
    public void openMapsWithRoute(String str, String str2) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("google.navigation:q=" + str + "&mode=" + str2));
        intent.addFlags(268435456);
        if (intent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(intent);
        }
    }

    @ReactMethod
    public void shareTextToLine(ReadableMap readableMap) {
        ComponentName componentName = new ComponentName("jp.naver.line.android", "jp.naver.line.android.activity.selectchat.SelectChatActivity");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setFlags(268435456);
        intent.setType("text/plain");
        if (readableMap.hasKey("text")) {
            intent.putExtra("android.intent.extra.TEXT", readableMap.getString("text"));
        }
        intent.setComponent(componentName);
        this.reactContext.startActivity(intent);
    }

    @ReactMethod
    public void shareImageToInstagram(String str, String str2) {
        Intent intent = new Intent();
        intent.setPackage("com.instagram.android");
        intent.setFlags(268435456);
        intent.setAction("android.intent.action.SEND");
        intent.setType(str);
        intent.putExtra("android.intent.extra.STREAM", Uri.parse(str2));
        this.reactContext.startActivity(intent);
    }

    @ReactMethod
    public void openSettings(String str) {
        Intent intent = new Intent(str);
        intent.setFlags(268435456);
        if (intent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(intent);
        }
    }

    @ReactMethod
    public void openFileChooser(ReadableMap readableMap, String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (readableMap.hasKey("subject")) {
            intent.putExtra("android.intent.extra.SUBJECT", readableMap.getString("subject"));
        }
        File file = new File(readableMap.getString("fileUrl"));
        if (Build.VERSION.SDK_INT > 23) {
            ReactApplicationContext reactApplicationContext = this.reactContext;
            intent.setDataAndType(FileProvider.getUriForFile(reactApplicationContext, this.reactContext.getPackageName() + ".fileprovider", file), readableMap.getString("type"));
        } else {
            intent.setDataAndType(Uri.fromFile(file), readableMap.getString("type"));
        }
        intent.addFlags(268435456);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.startActivity(Intent.createChooser(intent, str));
        }
    }

    @ReactMethod
    public void openEmailApp() {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.APP_EMAIL");
        if (intent.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(intent);
        }
    }
}
