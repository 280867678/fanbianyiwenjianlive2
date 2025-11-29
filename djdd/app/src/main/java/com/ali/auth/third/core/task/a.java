package com.ali.auth.third.core.task;

import android.os.AsyncTask;
import android.webkit.CookieSyncManager;
import com.ali.auth.third.core.callback.InitResultCallback;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.device.DeviceInfo;
import com.ali.auth.third.core.exception.AlibabaSDKException;
import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.model.KernelMessageConstants;
import com.ali.auth.third.core.service.CredentialService;
import com.ali.auth.third.core.service.MemberExecutorService;
import com.ali.auth.third.core.service.RpcService;
import com.ali.auth.third.core.service.StorageService;
import com.ali.auth.third.core.service.UserTrackerService;
import com.ali.auth.third.core.service.impl.CredentialManager;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.core.util.ReflectionUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.util.Collections;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private InitResultCallback f1003a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f1004b;

    public a(InitResultCallback initResultCallback, Integer num) {
        this.f1003a = initResultCallback;
        this.f1004b = num;
    }

    private Object a(String str, String[] strArr, Object[] objArr) {
        try {
            return ReflectionUtils.newInstance(str, strArr, objArr);
        } catch (NoSuchMethodError e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private boolean a(com.ali.auth.third.core.registry.a aVar) {
        boolean z;
        SDKLogger.d(m185("瞵ꤚ\uea0eﾋ").intern(), m185("瞮ꤑ\uea00ﾖ瞯꤀\uea02ﾍ瞏꤀\uea08ﾍ瞽ꤓ\uea02").intern());
        try {
            Class.forName(m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾌ瞹ꤗ\uea12ﾍ瞵꤀\uea1eﾘ瞩ꤕ\uea15ﾛ矲ꤧ\uea02ﾜ瞩꤆\uea0eﾋ瞥ꤳ\uea12ﾞ瞮ꤐ\uea30ﾍ瞽꤄\uea17ﾚ瞮").intern());
            try {
                KernelContext.isMini = false;
                KernelContext.sdkVersion = KernelContext.SDK_VERSION_STD;
            } catch (Throwable unused) {
            }
            z = true;
        } catch (Throwable unused2) {
            z = false;
        }
        try {
            aVar.a(new Class[]{StorageService.class}, a(z ? m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾌ瞹ꤗ\uea12ﾍ瞵꤀\uea1eﾘ瞩ꤕ\uea15ﾛ矲ꤧ\uea02ﾜ瞩꤆\uea0eﾋ瞥ꤳ\uea12ﾞ瞮ꤐ\uea30ﾍ瞽꤄\uea17ﾚ瞮").intern() : m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾜ瞳꤆\uea02\uffd1瞯꤀\uea08ﾍ瞽ꤓ\uea02\uffd1瞟ꤛ\uea0aﾒ瞳ꤚ\uea34ﾋ瞳꤆\uea06ﾘ瞹ꤧ\uea02ﾍ瞪ꤝ\uea04ﾚ瞕ꤙ\uea17ﾓ").intern(), null, null), null);
            KernelContext.storageService = (StorageService) aVar.a(StorageService.class, null);
            return true;
        } catch (NoSuchMethodError e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private boolean b(com.ali.auth.third.core.registry.a aVar) {
        boolean z;
        SDKLogger.d(m185("瞵ꤚ\uea0eﾋ").intern(), m185("瞮ꤑ\uea00ﾖ瞯꤀\uea02ﾍ瞎꤄\uea04").intern());
        try {
            Class.forName(m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾒ瞨ꤛ\uea17\uffd1瞮꤄\uea04\uffd1瞵ꤙ\uea17ﾓ矲ꤹ\uea13ﾐ瞬ꤦ\uea17ﾜ瞏ꤑ\uea15ﾉ瞵ꤗ\uea02ﾶ瞱꤄\uea0b").intern());
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        try {
            aVar.a(new Class[]{RpcService.class}, a(z ? m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾒ瞨ꤛ\uea17\uffd1瞮꤄\uea04\uffd1瞵ꤙ\uea17ﾓ矲ꤹ\uea13ﾐ瞬ꤦ\uea17ﾜ瞏ꤑ\uea15ﾉ瞵ꤗ\uea02ﾶ瞱꤄\uea0b").intern() : m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾜ瞳꤆\uea02\uffd1瞮꤄\uea04\uffd1瞟ꤛ\uea0aﾒ瞎꤄\uea04ﾬ瞹꤆\uea11ﾖ瞿ꤑ\uea2eﾒ瞬ꤘ").intern(), null, null), null);
            return true;
        } catch (NoSuchMethodError e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private void c() {
        DeviceInfo.init(KernelContext.context);
    }

    private boolean c(com.ali.auth.third.core.registry.a aVar) {
        boolean z;
        SDKLogger.d(m185("瞵ꤚ\uea0eﾋ").intern(), m185("瞮ꤑ\uea00ﾖ瞯꤀\uea02ﾍ瞉꤇\uea02ﾍ瞈꤆\uea06ﾜ瞷").intern());
        try {
            String intern = m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾊ瞨\ua95a\uea32ﾌ瞹꤆\uea33ﾍ瞽ꤗ\uea0cﾚ瞮ꤽ\uea0aﾏ瞰").intern();
            try {
                Class.forName(m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾊ瞨\ua95a\uea32ﾌ瞹꤆\uea33ﾍ瞽ꤗ\uea0cﾚ瞮ꤽ\uea0aﾏ瞰").intern());
                z = true;
            } catch (Throwable unused) {
                z = false;
            }
            if (!z) {
                intern = m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾜ瞳꤆\uea02\uffd1瞩꤀\uea49ﾪ瞯ꤑ\uea15ﾫ瞮ꤕ\uea04ﾚ瞮").intern();
            }
            aVar.a(new Class[]{UserTrackerService.class}, a(intern, null, null), null);
            return true;
        } catch (NoSuchMethodError e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private boolean d() {
        try {
            Class.forName(AsyncTask.class.getName());
        } catch (Exception unused) {
        }
        KernelContext.wrapServiceRegistry();
        ConfigManager.getInstance().init(this.f1004b.intValue());
        com.ali.auth.third.core.registry.a aVar = KernelContext.serviceRegistry;
        boolean z = false;
        if (!b(aVar) || !a(aVar) || !c(aVar)) {
            return false;
        }
        aVar.a(new Class[]{MemberExecutorService.class, ExecutorService.class}, KernelContext.executorService, Collections.singletonMap(m185("瞬ꤘ\uea12ﾘ瞵ꤚ\uea49ﾉ瞹ꤚ\uea03ﾐ瞮").intern(), m185("瞷ꤑ\uea15ﾑ瞹ꤘ").intern()));
        aVar.a(new Class[]{CredentialService.class}, CredentialManager.INSTANCE, Collections.singletonMap(m185("瞯ꤗ\uea08ﾏ").intern(), m185("瞯ꤍ\uea14ﾋ瞹ꤙ").intern()));
        KernelContext.credentialService = (CredentialService) aVar.a(CredentialService.class, null);
        if (e() || f()) {
            z = true;
        }
        if (!KernelContext.isMini) {
            g();
        }
        SDKLogger.d(m185("瞵ꤚ\uea0eﾋ").intern(), m185("瞕ꤺ\uea2eﾫ矼ꤧ\uea32ﾼ瞟ꤱ\uea34ﾬ").intern());
        return z;
    }

    private boolean e() {
        String intern = m185("瞵ꤚ\uea0eﾋ").intern();
        SDKLogger.d(intern, m185("瞮ꤑ\uea00ﾖ瞯꤀\uea02ﾍ矼ꤘ\uea08ﾘ瞵ꤚ\uea47ﾌ瞹꤆\uea11ﾖ瞿ꤑ").intern());
        try {
            ReflectionUtils.invoke(m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾓ瞳ꤓ\uea0eﾑ矲ꤸ\uea08ﾘ瞵ꤚ\uea2bﾖ瞺ꤑ\uea04ﾆ瞿ꤘ\uea02ﾾ瞸ꤕ\uea17ﾋ瞹꤆").intern(), intern, null, Class.forName(m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾓ瞳ꤓ\uea0eﾑ矲ꤸ\uea08ﾘ瞵ꤚ\uea2bﾖ瞺ꤑ\uea04ﾆ瞿ꤘ\uea02ﾾ瞸ꤕ\uea17ﾋ瞹꤆").intern()), null);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private boolean f() {
        String intern = m185("瞵ꤚ\uea0eﾋ").intern();
        SDKLogger.d(intern, m185("瞮ꤑ\uea00ﾖ瞯꤀\uea02ﾍ矼ꤛ\uea01ﾙ瞰ꤝ\uea09ﾚ矼ꤘ\uea08ﾘ瞵ꤚ\uea47ﾌ瞹꤆\uea11ﾖ瞿ꤑ").intern());
        try {
            ReflectionUtils.invoke(m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾐ瞺ꤒ\uea0bﾖ瞲ꤑ\uea49ﾓ瞳ꤓ\uea0eﾑ矲ꤸ\uea08ﾘ瞵ꤚ\uea2bﾖ瞺ꤑ\uea04ﾆ瞿ꤘ\uea02ﾾ瞸ꤕ\uea17ﾋ瞹꤆").intern(), intern, null, Class.forName(m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾐ瞺ꤒ\uea0bﾖ瞲ꤑ\uea49ﾓ瞳ꤓ\uea0eﾑ矲ꤸ\uea08ﾘ瞵ꤚ\uea2bﾖ瞺ꤑ\uea04ﾆ瞿ꤘ\uea02ﾾ瞸ꤕ\uea17ﾋ瞹꤆").intern()), null);
            KernelContext.supportOfflineLogin = true;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private boolean g() {
        String intern = m185("瞵ꤚ\uea0eﾋ").intern();
        SDKLogger.d(intern, m185("瞮ꤑ\uea00ﾖ瞯꤀\uea02ﾍ矼ꤕ\uea04ﾜ瞳꤁\uea09ﾋ矼ꤘ\uea0eﾑ瞷\ua954\uea14ﾚ瞮꤂\uea0eﾜ瞹").intern());
        try {
            ReflectionUtils.invoke(m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾞ瞿ꤗ\uea08ﾊ瞲꤀\uea0bﾖ瞲ꤟ\uea49ﾾ瞿ꤗ\uea08ﾊ瞲꤀\uea2bﾖ瞲ꤟ\uea2bﾖ瞺ꤑ\uea04ﾆ瞿ꤘ\uea02ﾾ瞸ꤕ\uea17ﾋ瞹꤆").intern(), intern, null, Class.forName(m185("瞿ꤛ\uea0a\uffd1瞽ꤘ\uea0e\uffd1瞽꤁\uea13ﾗ矲꤀\uea0fﾖ瞮ꤐ\uea49ﾞ瞿ꤗ\uea08ﾊ瞲꤀\uea0bﾖ瞲ꤟ\uea49ﾾ瞿ꤗ\uea08ﾊ瞲꤀\uea2bﾖ瞲ꤟ\uea2bﾖ瞺ꤑ\uea04ﾆ瞿ꤘ\uea02ﾾ瞸ꤕ\uea17ﾋ瞹꤆").intern()), null);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private void h() {
        String intern = m185("瞵ꤚ\uea0eﾋ").intern();
        try {
            long i2 = i();
            SDKLogger.e(intern, m185("瞨ꤝ\uea0aﾚ瞏꤀\uea06ﾒ瞬ꥉ").intern() + i2);
            KernelContext.timestamp = i2;
        } catch (Exception e2) {
            SDKLogger.e(intern, e2.getMessage(), e2);
        }
        if (!a()) {
            SDKLogger.d(intern, m185("矼ꤽ\uea29ﾶ瞈\ua954\uea21ﾾ瞕ꤸ\uea32ﾭ瞙").intern());
            KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.core.task.a.1
                /* renamed from: ًًًٍٍٍٍَََُُِِِِْٖٟٜٜٟٟٖٓٙٚٙٔٛ٘ٛٔٔٚٝ٘ٛٛٞ  reason: not valid java name and contains not printable characters */
                private static String m186(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 24935));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 63971));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 14700));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًًٌٍٍٍٍَُُُُِّْْٜٜٕٖٕٖٖٛٞٞٓٝٗٚٔٝٚٙٝٝٗ  reason: not valid java name and contains not printable characters */
                private static int m187(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ 495412113;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.f1003a != null) {
                        a.this.f1003a.onFailure(-1, m186("愔閭㤞ﾉ愎呂㤉\uffdf愕閭㤋ﾖ愔聯㤉ﾍ慇礪㤍ﾖ愋").intern());
                    }
                }
            });
            return;
        }
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.core.task.a.2
            /* renamed from: ًٌٌٌٍََُُُِِِِّْْٜٕٜٟٟٕ٘٘ٞٚٓٔ٘ٓٞٗٛٗٙٗٙٝٝ  reason: not valid java name and contains not printable characters */
            private static String m188(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 11604));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 60889));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 16506));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٍٍٍََُُِِّّّْْْٜٕٜٖٕٜٖٜٕٓٞٔ٘ٝ٘ٞٓٝ٘٘ٔٔٛ  reason: not valid java name and contains not printable characters */
            private static int m189(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-579351174);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f1003a != null) {
                    a.this.f1003a.onSuccess();
                }
            }
        });
        KernelContext.isInitOk = true;
        SDKLogger.d(intern, m185("瞕ꤺ\uea2eﾫ矼ꤧ\uea32ﾼ瞟ꤱ\uea34ﾬ").intern());
    }

    private long i() {
        File file = new File(KernelContext.context.getFilesDir().getAbsolutePath() + File.separator + m185("瞨ꤝ\uea0aﾚ瞯꤀\uea06ﾒ瞬").intern());
        if (file.exists()) {
            return file.lastModified();
        }
        try {
            file.createNewFile();
            return file.lastModified();
        } catch (Exception e2) {
            SDKLogger.e(m185("瞵ꤚ\uea0eﾋ").intern(), e2.getMessage(), e2);
            return 0L;
        }
    }

    /* renamed from: ٌٍٍٍََُُُِِّْْْْْٖٜٖٟٕٖٕٜٜٜٔٛٚٓ٘ٚٗٙ٘٘ٗٙٛ  reason: not valid java name and contains not printable characters */
    private static int m184(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 545773065;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍَُِّّّْْْٟٟ٘٘ٓٞٝٗٗٗ٘ٞٝٚٛٝٙ٘ٛٓٙٓٓٔٞٗ  reason: not valid java name and contains not printable characters */
    private static String m185(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30684));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43380));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60007));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected void a(Throwable th) {
        String str;
        int i2;
        KernelContext.isInitOk = false;
        if (th instanceof AlibabaSDKException) {
            AlibabaSDKException alibabaSDKException = (AlibabaSDKException) th;
            if (alibabaSDKException.getSDKMessage() != null) {
                Message sDKMessage = alibabaSDKException.getSDKMessage();
                i2 = sDKMessage.code;
                str = sDKMessage.message;
                CommonUtils.onFailure(this.f1003a, i2, str);
            }
        }
        i2 = KernelMessageConstants.GENERIC_SYSTEM_ERROR;
        str = CommonUtils.toString(th);
        CommonUtils.onFailure(this.f1003a, i2, str);
    }

    public boolean a() {
        String intern = m185("瞵ꤚ\uea0eﾋ").intern();
        SDKLogger.d(intern, m185("瞯ꤐ\uea0c\uffdf瞪ꤑ\uea15ﾌ瞵ꤛ\uea09\uffdf矡\ua954").intern() + ConfigManager.SDK_VERSION.toString());
        c();
        if (KernelContext.syncInitialized) {
            return true;
        }
        try {
            CookieSyncManager.createInstance(KernelContext.getApplicationContext());
            if (!d()) {
                return false;
            }
            KernelContext.syncInitialized = true;
            return true;
        } catch (Throwable th) {
            SDKLogger.e(intern, m185("瞺ꤕ\uea0eﾓ矼꤀\uea08\uffdf瞯ꤍ\uea09ﾜ矼꤇\uea13ﾞ瞮꤀").intern(), th);
            a(th);
            return false;
        }
    }

    protected void b() {
        KernelContext.initLock.unlock();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            KernelContext.initLock.lock();
            h();
        } finally {
            try {
            } finally {
            }
        }
    }
}
