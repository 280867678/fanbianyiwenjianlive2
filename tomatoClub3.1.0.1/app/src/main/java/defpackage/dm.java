package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.v4.app.NotificationCompat;
import android.util.Log;
import cn.jiguang.net.HttpUtils;
import com.amazonaws.services.s3.model.InstructionFileId;
import de.greenrobot.event.EventBus;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: AgentPicUploadUtils.java */
/* renamed from: dm  reason: default package */
/* loaded from: classes2.dex */
public class dm {

    /* compiled from: AgentPicUploadUtils.java */
    /* renamed from: dm$a */
    /* loaded from: classes2.dex */
    static class a extends Thread {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ double c;

        a(String str, String str2, double d) {
            this.a = str;
            this.b = str2;
            this.c = d;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String uuid = UUID.randomUUID().toString();
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.a).openConnection();
                httpURLConnection.setReadTimeout(300000);
                httpURLConnection.setConnectTimeout(300000);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                int i = 0;
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Charset", "chset");
                httpURLConnection.setRequestProperty("connection", "keep-alive");
                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + uuid);
                Bitmap decodeFile = BitmapFactory.decodeFile(this.b);
                String substring = this.b.substring(this.b.lastIndexOf(HttpUtils.PATHS_SEPARATOR) + 1);
                String substring2 = substring.substring(substring.lastIndexOf(InstructionFileId.DOT) + 1);
                Log.d("ImageUpLoad", "fileName is " + substring + " suffixStr is " + substring2);
                if (decodeFile != null) {
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("--");
                    stringBuffer.append(uuid);
                    stringBuffer.append("\r\n");
                    stringBuffer.append("Content-Disposition: form-data; name=\"pay_screen_shot\"; filename=\"" + substring + "\"\r\n");
                    stringBuffer.append(String.format("Content-Type: image/%s; charset=%s%s", substring2, "chset", "\r\n"));
                    stringBuffer.append("\r\n");
                    dataOutputStream.write(stringBuffer.toString().getBytes());
                    InputStream a = dm.a(decodeFile, this.c);
                    byte[] bArr = new byte[4096];
                    long available = a.available();
                    long j = 0;
                    while (true) {
                        int read = a.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        dataOutputStream.write(bArr, i, read);
                        long j2 = available;
                        long j3 = j + read;
                        dataOutputStream = dataOutputStream;
                        Log.d("ImageUpLoad", "ImageUpLoad percent is " + (j3 / j2));
                        available = j2;
                        j = j3;
                        i = 0;
                    }
                    DataOutputStream dataOutputStream2 = dataOutputStream;
                    a.close();
                    dataOutputStream2.write("\r\n".getBytes());
                    dataOutputStream2.write(("--" + uuid + "--\r\n").getBytes());
                    dataOutputStream2.flush();
                    Log.d("ImageUpLoad", "fileName totLen is " + available + " fileoutput len is " + dataOutputStream2.size());
                    if (httpURLConnection.getResponseCode() == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int read2 = inputStream.read(bArr2);
                            if (read2 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, read2);
                        }
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                        byteArrayOutputStream.close();
                        inputStream.close();
                        if (new JSONObject(byteArrayOutputStream2).getInt(NotificationCompat.CATEGORY_STATUS) == 1) {
                            Log.d("ImageUpLoad", "上传成功");
                            b bVar = new b("成功");
                            bVar.a(this.b);
                            EventBus.getDefault().post(bVar);
                        } else {
                            Log.d("ImageUpLoad", "上传失败");
                            EventBus.getDefault().post(new b("失败"));
                        }
                    } else {
                        Log.d("ImageUpLoad", "访问上传地址失败");
                        EventBus.getDefault().post(new b("失败"));
                    }
                    dataOutputStream2.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
                EventBus.getDefault().post(new b("失败"));
            }
        }
    }

    /* compiled from: AgentPicUploadUtils.java */
    /* renamed from: dm$b */
    /* loaded from: classes2.dex */
    public static class b {
        String a;
        String b;

        public b(String str) {
            this.a = str;
        }

        public void a(String str) {
            this.b = str;
        }

        public String b() {
            return this.b;
        }

        public String a() {
            return this.a;
        }
    }

    public static InputStream a(Bitmap bitmap, double d) {
        if (d > 1.0d) {
            d = 1.0d;
        }
        if (d < 0.0d) {
            d = 0.0d;
        }
        int i = (int) (100.0d * d);
        Log.d("ImageUpLoad", "bitmap2InputStream quality is " + d + " iQuality is " + i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            Log.d("ImageUpLoad", "before compress size is " + byteArrayOutputStream.size());
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            Log.d("ImageUpLoad", "after compress size is " + byteArrayInputStream.available());
            byteArrayOutputStream.close();
            return byteArrayInputStream;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String a(String str, double d, String str2) {
        new a(str2, str, d).start();
        return "";
    }
}
