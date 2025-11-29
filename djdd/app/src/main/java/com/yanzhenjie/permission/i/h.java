package com.yanzhenjie.permission.i;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ContactsWriteTest.java */
/* loaded from: classes.dex */
class h implements m {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6142b = "PERMISSION";

    /* renamed from: a  reason: collision with root package name */
    private ContentResolver f6143a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(ContentResolver contentResolver) {
        this.f6143a = contentResolver;
    }

    private boolean a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(m5439("镚盼㦻ﾠ镋盲㦢ﾋ镉盾㦸ﾠ镁盹").intern(), Long.valueOf(ContentUris.parseId(this.f6143a.insert(ContactsContract.RawContacts.CONTENT_URI, contentValues))));
        String intern = m5439("镸盘㦞ﾲ镡盎㦟ﾶ镧盓").intern();
        contentValues.put(m5439("镌盼㦸ﾞ错").intern(), intern);
        contentValues.put(m5439("镌盼㦸ﾞ锚").intern(), intern);
        contentValues.put(m5439("镅直㦡ﾚ镜盤㦼ﾚ").intern(), m5439("镞盳㦨\uffd1镉盳㦨ﾍ镇直㦨\uffd1镋盨㦾ﾌ镇盯㧢ﾖ镜相㦡\uffd0镆盼㦡ﾚ").intern());
        return ContentUris.parseId(this.f6143a.insert(ContactsContract.Data.CONTENT_URI, contentValues)) > 0;
    }

    /* renamed from: ًًٌٍٍٍٍََُُُِِِِّّْٕٕٟٜٔٔٔٗٓٞٚٞٔٞٓٚٙٙ٘ٗٞ  reason: not valid java name and contains not printable characters */
    private static int m5438(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1480819219;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٍَُُُُُّّْْْٟٖٟٕٖٜٖٝٔٗٝٗٔٚٗٙٛٝٙٞٛٗٞٚٛٔٞٗ  reason: not valid java name and contains not printable characters */
    private static String m5439(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38184));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30365));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 14796));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        Cursor query = this.f6143a.query(ContactsContract.Data.CONTENT_URI, new String[]{m5439("镚盼㦻ﾠ镋盲㦢ﾋ镉盾㦸ﾠ镁盹").intern()}, m5439("镅直㦡ﾚ镜盤㦼ﾚ锕皢㧬ﾞ镆盹㧬ﾛ镉盩㦭ￎ锕皢").intern(), new String[]{m5439("镞盳㦨\uffd1镉盳㦨ﾍ镇直㦨\uffd1镋盨㦾ﾌ镇盯㧢ﾖ镜相㦡\uffd0镆盼㦡ﾚ").intern(), m5439("镸盘㦞ﾲ镡盎㦟ﾶ镧盓").intern()}, null);
        if (query == null) {
            return false;
        }
        if (query.moveToFirst()) {
            long j2 = query.getLong(0);
            query.close();
            return a(j2);
        }
        query.close();
        return a();
    }

    private void a(long j2, long j3) {
        ContentResolver contentResolver = this.f6143a;
        Uri uri = ContactsContract.RawContacts.CONTENT_URI;
        String[] strArr = {Long.toString(j2)};
        String intern = m5439("長直㦨ￂ锗").intern();
        contentResolver.delete(uri, intern, strArr);
        this.f6143a.delete(ContactsContract.Data.CONTENT_URI, intern, new String[]{Long.toString(j3)});
    }

    private boolean a(long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(m5439("镚盼㦻ﾠ镋盲㦢ﾋ镉盾㦸ﾠ镁盹").intern(), Long.valueOf(j2));
        String intern = m5439("镸盘㦞ﾲ镡盎㦟ﾶ镧盓").intern();
        contentValues.put(m5439("镌盼㦸ﾞ错").intern(), intern);
        contentValues.put(m5439("镌盼㦸ﾞ锚").intern(), intern);
        contentValues.put(m5439("镅直㦡ﾚ镜盤㦼ﾚ").intern(), m5439("镞盳㦨\uffd1镉盳㦨ﾍ镇直㦨\uffd1镋盨㦾ﾌ镇盯㧢ﾖ镜相㦡\uffd0镆盼㦡ﾚ").intern());
        return ContentUris.parseId(this.f6143a.insert(ContactsContract.Data.CONTENT_URI, contentValues)) > 0;
    }
}
