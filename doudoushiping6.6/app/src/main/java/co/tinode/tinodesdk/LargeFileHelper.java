package co.tinode.tinodesdk;

import android.util.Log;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.jetty.http.C20552k;

/* loaded from: classes3.dex */
public class LargeFileHelper {
    private static final String BOUNDARY = "*****" + Long.toString(System.currentTimeMillis()) + "*****";
    private static final int BUFFER_SIZE = 65536;
    private static final String LINE_END = "\r\n";
    private static final String TWO_HYPHENS = "--";
    private String mApiKey;
    private String mAuthToken;
    private boolean mCancel = false;
    private String mHost;
    private URL mUrlUpload;
    private String mUserAgent;

    /* loaded from: classes3.dex */
    public interface FileHelperProgress {
        void onProgress(long j, long j2);
    }

    public LargeFileHelper(URL url, String str, String str2, String str3) {
        this.mUrlUpload = url;
        this.mHost = this.mUrlUpload.getHost();
        this.mApiKey = str;
        this.mAuthToken = str2;
        this.mUserAgent = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MsgServerCtrl upload(InputStream inputStream, String str, String str2, long j, FileHelperProgress fileHelperProgress) throws IOException {
        HttpURLConnection httpURLConnection;
        Throwable th;
        MsgServerCtrl msgServerCtrl;
        Exception e;
        this.mCancel = false;
        MsgServerCtrl msgServerCtrl2 = null;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) this.mUrlUpload.openConnection();
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = msgServerCtrl2;
            }
        } catch (Exception e2) {
            e = e2;
            msgServerCtrl = null;
        }
        try {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Connection", C20552k.f63461J);
            httpURLConnection.setRequestProperty("User-Agent", this.mUserAgent);
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + BOUNDARY);
            httpURLConnection.setRequestProperty("X-Tinode-APIKey", this.mApiKey);
            httpURLConnection.setRequestProperty("Authorization", "Token " + this.mAuthToken);
            httpURLConnection.setChunkedStreamingMode(0);
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(httpURLConnection.getOutputStream()));
            dataOutputStream.writeBytes(TWO_HYPHENS + BOUNDARY + "\r\n");
            dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"file\"; filename=\"" + str + "\"\r\n");
            StringBuilder sb = new StringBuilder();
            sb.append("Content-Type: ");
            sb.append(str2);
            sb.append("\r\n");
            dataOutputStream.writeBytes(sb.toString());
            dataOutputStream.writeBytes("Content-Transfer-Encoding: binary\r\n");
            dataOutputStream.writeBytes("\r\n");
            copyStream(inputStream, dataOutputStream, j, fileHelperProgress);
            dataOutputStream.writeBytes("\r\n");
            dataOutputStream.writeBytes(TWO_HYPHENS + BOUNDARY + TWO_HYPHENS + "\r\n");
            dataOutputStream.flush();
            dataOutputStream.close();
            if (httpURLConnection.getResponseCode() == 200) {
                InputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                MsgServerCtrl readServerResponse = readServerResponse(bufferedInputStream);
                Log.e("上传结果", "" + new Gson().toJson(readServerResponse));
                bufferedInputStream.close();
                if (httpURLConnection == null) {
                    return readServerResponse;
                }
                httpURLConnection.disconnect();
                return readServerResponse;
            }
            throw new IOException("Failed to upload: " + httpURLConnection.getResponseMessage() + " (" + httpURLConnection.getResponseCode() + ")");
        } catch (Exception e3) {
            e = e3;
            msgServerCtrl = null;
            httpURLConnection2 = httpURLConnection;
            e.printStackTrace();
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            msgServerCtrl2 = msgServerCtrl;
            return msgServerCtrl2;
        } catch (Throwable th3) {
            th = th3;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    public PromisedReply<MsgServerCtrl> uploadFuture(final InputStream inputStream, final String str, final String str2, final long j, final FileHelperProgress fileHelperProgress) {
        final PromisedReply<MsgServerCtrl> promisedReply = new PromisedReply<>();
        new Thread(new Runnable() { // from class: co.tinode.tinodesdk.LargeFileHelper.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    promisedReply.resolve(LargeFileHelper.this.upload(inputStream, str, str2, j, fileHelperProgress));
                } catch (Exception e) {
                    try {
                        promisedReply.reject(e);
                    } catch (Exception unused) {
                    }
                }
            }
        }).start();
        return promisedReply;
    }

    public long download(String str, OutputStream outputStream, FileHelperProgress fileHelperProgress) throws IOException {
        Throwable th;
        URL url = new URL(str);
        if (!url.getHost().equals(this.mHost)) {
            return 0L;
        }
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnection = (HttpURLConnection) url.openConnection();
            try {
                httpURLConnection.setRequestProperty("X-Tinode-APIKey", this.mApiKey);
                httpURLConnection.setRequestProperty("Authorization", "Token " + this.mAuthToken);
                long copyStream = copyStream(new BufferedInputStream(httpURLConnection.getInputStream()), outputStream, httpURLConnection.getContentLength(), fileHelperProgress);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return copyStream;
            } catch (Throwable th2) {
                th = th2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public PromisedReply<Long> downloadFuture(final String str, final OutputStream outputStream, final FileHelperProgress fileHelperProgress) {
        final PromisedReply<Long> promisedReply = new PromisedReply<>();
        new Thread(new Runnable() { // from class: co.tinode.tinodesdk.LargeFileHelper.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    promisedReply.resolve(Long.valueOf(LargeFileHelper.this.download(str, outputStream, fileHelperProgress)));
                } catch (Exception e) {
                    try {
                        promisedReply.reject(e);
                    } catch (Exception unused) {
                    }
                }
            }
        }).start();
        return promisedReply;
    }

    public void cancel() {
        this.mCancel = true;
    }

    private int copyStream(InputStream inputStream, OutputStream outputStream, long j, FileHelperProgress fileHelperProgress) throws IOException {
        byte[] bArr = new byte[65536];
        int i = 0;
        do {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return i;
            }
            i += read;
            outputStream.write(bArr, 0, read);
            if (fileHelperProgress != null) {
                fileHelperProgress.onProgress(i, j);
            }
        } while (!this.mCancel);
        this.mCancel = false;
        throw new IOException("cancelled");
    }

    private MsgServerCtrl readServerResponse(InputStream inputStream) throws IOException {
        ObjectMapper jsonMapper = Tinode.getJsonMapper();
        JsonParser createParser = jsonMapper.getFactory().createParser(inputStream);
        if (createParser.mo52548n() != JsonToken.START_OBJECT) {
            throw new JsonParseException(createParser, "Packet must start with an object", createParser.mo52549k());
        } else if (createParser.mo52548n() == JsonToken.END_OBJECT) {
            return null;
        } else {
            String E = createParser.mo52585E();
            createParser.mo52548n();
            AbstractC4920e eVar = (AbstractC4920e) jsonMapper.readTree(createParser);
            if (E.equals("ctrl")) {
                return (MsgServerCtrl) jsonMapper.readValue(eVar.mo53154j(), MsgServerCtrl.class);
            }
            throw new JsonParseException(createParser, "Unexpected message '" + E + "'", createParser.mo52549k());
        }
    }

    public Map<String, String> headers() {
        HashMap hashMap = new HashMap();
        hashMap.put("X-Tinode-APIKey", this.mApiKey);
        hashMap.put("Authorization", "Token " + this.mAuthToken);
        return hashMap;
    }
}
