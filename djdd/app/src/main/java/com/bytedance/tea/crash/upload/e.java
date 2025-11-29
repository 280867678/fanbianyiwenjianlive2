package com.bytedance.tea.crash.upload;

import com.pgl.sys.ces.out.ISdkLite;
import d.g.a.a.a;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.zip.GZIPOutputStream;

/* compiled from: MultipartUtility.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f3568a;

    /* renamed from: b  reason: collision with root package name */
    private HttpURLConnection f3569b;

    /* renamed from: c  reason: collision with root package name */
    private String f3570c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3571d;

    /* renamed from: e  reason: collision with root package name */
    private DataOutputStream f3572e;

    /* renamed from: f  reason: collision with root package name */
    private GZIPOutputStream f3573f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(String str, String str2, boolean z) throws IOException {
        this.f3570c = str2;
        this.f3571d = z;
        StringBuilder sb = new StringBuilder();
        String intern = m2551("밓邬\uf3fe").intern();
        sb.append(intern);
        sb.append(System.currentTimeMillis());
        sb.append(intern);
        this.f3568a = sb.toString();
        this.f3569b = (HttpURLConnection) new URL(str).openConnection();
        this.f3569b.setUseCaches(false);
        this.f3569b.setDoOutput(true);
        this.f3569b.setDoInput(true);
        this.f3569b.setRequestMethod(m2551("밂邢\uf3ecﾫ").intern());
        HttpURLConnection httpURLConnection = this.f3569b;
        httpURLConnection.setRequestProperty(m2551("밑邂\uf3d1ﾋ밷邃\uf3cbￒ밆邔\uf3cfﾚ").intern(), m2551("밿邘\uf3d3ﾋ밻邝\uf3deﾍ밦郂\uf3d9ﾐ밠邀\uf392ﾛ밳邙\uf3deￄ뱲邏\uf3d0ﾊ밼邉\uf3deﾍ밫郐").intern() + this.f3568a);
        if (z) {
            this.f3569b.setRequestProperty(m2551("밑邂\uf3d1ﾋ밷邃\uf3cbￒ밗邃\uf3dcﾐ밶還\uf3d1ﾘ").intern(), m2551("밵邗\uf3d6ﾏ").intern());
            this.f3573f = new GZIPOutputStream(this.f3569b.getOutputStream());
            return;
        }
        this.f3572e = new DataOutputStream(this.f3569b.getOutputStream());
    }

    /* renamed from: ًٌٌٍَُِِِِّْٕٖٜٟٖٕٜٜٟٓٝٝٞ٘ٞ٘ٝٚٝٗٗٓٙٛٔ٘ٗٓ  reason: not valid java name and contains not printable characters */
    private static String m2551(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48210));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37101));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62399));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍٍََُُُُِّْٖٜٜٜٖٖٕٕٜٕٖٞٝٚٛٝٙ٘ٗ٘ٛ٘ٛٛٝ٘ٞٛٗ  reason: not valid java name and contains not printable characters */
    private static int m2552(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-309476885);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(m2551("뱿郀").intern());
        sb.append(this.f3568a);
        String intern = m2551("뱟郧").intern();
        sb.append(intern);
        sb.append(m2551("밑邂\uf3d1ﾋ밷邃\uf3cbￒ밖還\uf3ccﾏ밽邞\uf3d6ﾋ밻邂\uf3d1ￅ뱲邋\uf3d0ﾍ밿郀\uf3dbﾞ밦邌\uf384\uffdf밼邌\uf3d2ﾚ뱯郏").intern());
        sb.append(str);
        sb.append(m2551("뱰").intern());
        sb.append(intern);
        sb.append(m2551("밑邂\uf3d1ﾋ밷邃\uf3cbￒ밆邔\uf3cfﾚ뱨郍\uf3cbﾚ밪邙\uf390ﾏ밾邌\uf3d6ﾑ뱩郍\uf3dcﾗ밳邟\uf3ccﾚ밦郐").intern());
        sb.append(this.f3570c);
        sb.append(intern);
        sb.append(intern);
        sb.append(str2);
        sb.append(intern);
        try {
            if (this.f3571d) {
                this.f3573f.write(sb.toString().getBytes());
            } else {
                this.f3572e.write(sb.toString().getBytes());
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void a(String str, File file) throws IOException {
        String name = file.getName();
        StringBuilder sb = new StringBuilder();
        sb.append(m2551("뱿郀").intern());
        sb.append(this.f3568a);
        String intern = m2551("뱟郧").intern();
        sb.append(intern);
        sb.append(m2551("밑邂\uf3d1ﾋ밷邃\uf3cbￒ밖還\uf3ccﾏ밽邞\uf3d6ﾋ밻邂\uf3d1ￅ뱲邋\uf3d0ﾍ밿郀\uf3dbﾞ밦邌\uf384\uffdf밼邌\uf3d2ﾚ뱯郏").intern());
        sb.append(str);
        sb.append(m2551("뱰郖\uf39fﾙ밻邁\uf3daﾑ밳邀\uf3daￂ뱰").intern());
        sb.append(name);
        sb.append(m2551("뱰").intern());
        sb.append(intern);
        sb.append(m2551("밑邂\uf3d1ﾋ밷邃\uf3cbￒ밆邟\uf3deﾑ밡邋\uf3daﾍ뱿邨\uf3d1ﾜ밽邉\uf3d6ﾑ밵郗\uf39fﾝ밻邃\uf3deﾍ밫").intern());
        sb.append(intern);
        sb.append(intern);
        if (this.f3571d) {
            this.f3573f.write(sb.toString().getBytes());
        } else {
            this.f3572e.write(sb.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[a.DEFAULT_SOCKET_BUFFER_SIZE];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read == -1) {
                break;
            } else if (this.f3571d) {
                this.f3573f.write(bArr, 0, read);
            } else {
                this.f3572e.write(bArr, 0, read);
            }
        }
        fileInputStream.close();
        if (this.f3571d) {
            this.f3573f.write(intern.getBytes());
            return;
        }
        this.f3572e.write(sb.toString().getBytes());
        this.f3572e.flush();
    }

    public String a() throws IOException {
        ArrayList<String> arrayList = new ArrayList();
        byte[] bytes = (m2551("뱟郧\uf392ￒ").intern() + this.f3568a + m2551("뱿郀").intern() + m2551("뱟郧").intern()).getBytes();
        if (this.f3571d) {
            this.f3573f.write(bytes);
            this.f3573f.finish();
            this.f3573f.close();
        } else {
            this.f3572e.write(bytes);
            this.f3572e.flush();
            this.f3572e.close();
        }
        int responseCode = this.f3569b.getResponseCode();
        if (responseCode == 200) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f3569b.getInputStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                arrayList.add(readLine);
            }
            bufferedReader.close();
            this.f3569b.disconnect();
            StringBuilder sb = new StringBuilder();
            for (String str : arrayList) {
                sb.append(str);
            }
            return sb.toString();
        }
        throw new IOException(m2551("밁邈\uf3cdﾉ밷邟\uf39fﾍ밷邙\uf3caﾍ밼邈\uf3db\uffdf밼邂\uf3d1ￒ밝邦\uf39fﾌ밦邌\uf3cbﾊ밡郗\uf39f").intern() + responseCode);
    }
}
