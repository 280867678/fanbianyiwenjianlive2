package com.one.cucumber.agent.agencyPayment.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.alipay.p066b.p067a.p068a.p074e.p075a.C2708a;
import com.one.cucumber.entity.event.VipPicUploadEvent;
import com.one.cucumber.utils.C10624ag;
import de.greenrobot.event.EventBus;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;
import org.eclipse.jetty.http.C20551j;
import org.json.JSONObject;
import org.jsoup.helper.C21214b;

/* loaded from: classes4.dex */
public class AgentPicUploadUtils {
    public static InputStream bitmap2InputStream(Bitmap bitmap, double d) {
        if (d > 1.0d) {
            d = 1.0d;
        }
        if (d < 0.0d) {
            d = 0.0d;
        }
        int i = (int) (100.0d * d);
        C10624ag.m36657b("ImageUpLoad", "bitmap2InputStream quality is " + d + " iQuality is " + i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            C10624ag.m36657b("ImageUpLoad", "before compress size is " + byteArrayOutputStream.size());
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            C10624ag.m36657b("ImageUpLoad", "after compress size is " + byteArrayInputStream.available());
            byteArrayOutputStream.close();
            return byteArrayInputStream;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.one.cucumber.agent.agencyPayment.utils.AgentPicUploadUtils$1] */
    public static String uploadFile(final String str, final double d, final String str2) {
        new Thread() { // from class: com.one.cucumber.agent.agencyPayment.utils.AgentPicUploadUtils.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String uuid = UUID.randomUUID().toString();
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
                    httpURLConnection.setReadTimeout(C2708a.f5299a);
                    httpURLConnection.setConnectTimeout(C2708a.f5299a);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Charset", "chset");
                    httpURLConnection.setRequestProperty("connection", C20551j.f63430e);
                    httpURLConnection.setRequestProperty("Content-Type", C21214b.f65834d + ";boundary=" + uuid);
                    Bitmap decodeFile = BitmapFactory.decodeFile(str);
                    String substring = str.substring(str.lastIndexOf("/") + 1);
                    String substring2 = substring.substring(substring.lastIndexOf(".") + 1);
                    C10624ag.m36660a("jinmu", "fileName is " + substring + " suffixStr is " + substring2);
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
                        InputStream bitmap2InputStream = AgentPicUploadUtils.bitmap2InputStream(decodeFile, d);
                        byte[] bArr = new byte[4096];
                        bitmap2InputStream.available();
                        while (true) {
                            int read = bitmap2InputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            dataOutputStream.write(bArr, 0, read);
                        }
                        bitmap2InputStream.close();
                        dataOutputStream.write("\r\n".getBytes());
                        dataOutputStream.write(("--" + uuid + "--\r\n").getBytes());
                        dataOutputStream.flush();
                        int responseCode = httpURLConnection.getResponseCode();
                        C10624ag.m36660a("jinmu", "conn.getResponseCode()=" + httpURLConnection.getResponseCode());
                        if (responseCode == 200) {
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
                            if (new JSONObject(byteArrayOutputStream2).getInt("status") == 1) {
                                C10624ag.m36660a("jinmu", "成功1");
                                PicUpload picUpload = new PicUpload("成功");
                                picUpload.setUrlPic(str);
                                EventBus.getDefault().post(picUpload);
                                EventBus.getDefault().post(new VipPicUploadEvent(true));
                            } else {
                                C10624ag.m36660a("jinmu", "失败1");
                                EventBus.getDefault().post(new PicUpload("失败"));
                                EventBus.getDefault().post(new VipPicUploadEvent(false));
                            }
                        } else {
                            C10624ag.m36660a("jinmu", "txt_load_pic_no_access1");
                            EventBus.getDefault().post(new PicUpload("失败"));
                            EventBus.getDefault().post(new VipPicUploadEvent(false));
                        }
                        dataOutputStream.close();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    C10624ag.m36660a("jinmu", "失败2");
                    EventBus.getDefault().post(new PicUpload("失败"));
                    EventBus.getDefault().post(new VipPicUploadEvent(false));
                }
            }
        }.start();
        return "";
    }

    /* loaded from: classes4.dex */
    public static class PicUpload {
        String message;
        String urlPic;

        public String getUrlPic() {
            return this.urlPic;
        }

        public void setUrlPic(String str) {
            this.urlPic = str;
        }

        public PicUpload(String str) {
            this.message = str;
        }

        public String getMessage() {
            return this.message;
        }

        public void setMessage(String str) {
            this.message = str;
        }
    }
}
