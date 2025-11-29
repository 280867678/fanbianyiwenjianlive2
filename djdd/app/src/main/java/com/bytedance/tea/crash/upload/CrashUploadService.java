package com.bytedance.tea.crash.upload;

import a.b.a.h0;
import android.app.IntentService;
import android.content.Intent;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.c.c.c.a.a;
import d.c.c.c.c.b;
import d.c.c.c.f;
import d.c.c.c.m.d;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CrashUploadService extends IntentService {
    public CrashUploadService() {
        super(m2537("棴犓ᨦﾌ棟犴ᨷﾓ棘犀ᨣﾬ棒犓ᨱﾖ棔犄").intern());
    }

    private f a(String str, String str2, String str3, f fVar) {
        if (fVar == null) {
            return new f(201);
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            jSONObject.put(m2537("棂犑ᨫﾐ棖犅ᨘﾌ棔犄ᨩﾚ").intern(), m2537("棙犄ᨰﾠ棇犓ᨨﾜ棒犒ᨴ").intern());
            str2 = jSONObject.toString();
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (fVar == f.NATIVE) {
            return b.a(str, str2, str3);
        }
        if (fVar == f.LAUNCH) {
            return b.a(str, str2);
        }
        return b.a(str, str2, b.a());
    }

    /* renamed from: ًٌٍٍٍٍٍَُُِِّّّْْٖٜٜٞ٘ٔ٘ٙٔٛٛٓٗٞٓ٘ٚٚ٘ٚٞٛٚ  reason: not valid java name and contains not printable characters */
    private static String m2537(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26807));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29409));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6727));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍََِّّّّّْٜٜٟٜٕٕٖٜٕٜٖٕٞٝٞٓٗٝٗٔٔٝٛٝٗٞ  reason: not valid java name and contains not printable characters */
    private static int m2538(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1782276764);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        System.exit(0);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(@h0 Intent intent) {
        if (intent != null) {
            f fVar = null;
            String intern = m2537("棔犓ᨦﾌ棟犾ᨳﾆ棇犄").intern();
            if (intent.hasExtra(intern)) {
                fVar = (f) intent.getSerializableExtra(intern);
            }
            String stringExtra = intent.getStringExtra(m2537("棂犑ᨫﾐ棖犅ᨘﾊ棅犍").intern());
            String stringExtra2 = intent.getStringExtra(m2537("棔犓ᨦﾌ棟犾ᨭﾌ棘犏ᨘﾉ棖犍ᨲﾚ").intern());
            String stringExtra3 = intent.getStringExtra(m2537("棔犓ᨦﾌ棟犾ᨮﾑ棑犎ᨘﾙ棞犍ᨢﾠ棇犀ᨳﾗ").intern());
            String stringExtra4 = intent.getStringExtra(m2537("棔犓ᨦﾌ棟犾ᨣﾊ棚犑ᨘﾙ棞犍ᨢﾠ棇犀ᨳﾗ").intern());
            b.a().a(getApplication());
            if (!TextUtils.isEmpty(stringExtra2) && !TextUtils.isEmpty(stringExtra) && !b.a().a(stringExtra3) && a(stringExtra, stringExtra2, stringExtra4, fVar).a()) {
                if (fVar == f.NATIVE) {
                    if (!d.a(new File(stringExtra3).getParentFile(), true)) {
                        b.a().a(a.a(stringExtra3));
                    }
                } else if (!TextUtils.isEmpty(stringExtra3) && !d.a(stringExtra3)) {
                    b.a().a(a.a(stringExtra3));
                }
            }
        }
    }
}
