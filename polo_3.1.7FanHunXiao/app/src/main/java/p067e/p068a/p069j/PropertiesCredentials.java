package p067e.p068a.p069j;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* renamed from: e.a.j.q */
/* loaded from: classes.dex */
public class PropertiesCredentials implements AWSCredentials {

    /* renamed from: a */
    public final String f11804a;

    /* renamed from: b */
    public final String f11805b;

    public PropertiesCredentials(File file) throws IOException {
        if (file.exists()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                Properties properties = new Properties();
                properties.load(fileInputStream);
                if (properties.getProperty("accessKey") == null || properties.getProperty("secretKey") == null) {
                    throw new IllegalArgumentException("The specified file (" + file.getAbsolutePath() + ") doesn't contain the expected properties 'accessKey' and 'secretKey'.");
                }
                this.f11804a = properties.getProperty("accessKey");
                this.f11805b = properties.getProperty("secretKey");
            } finally {
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
            }
        } else {
            throw new FileNotFoundException("File doesn't exist:  " + file.getAbsolutePath());
        }
    }

    @Override // p067e.p068a.p069j.AWSCredentials
    /* renamed from: a */
    public String mo10908a() {
        return this.f11804a;
    }

    @Override // p067e.p068a.p069j.AWSCredentials
    /* renamed from: b */
    public String mo10907b() {
        return this.f11805b;
    }

    public PropertiesCredentials(InputStream inputStream) throws IOException {
        Properties properties = new Properties();
        try {
            properties.load(inputStream);
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
            if (properties.getProperty("accessKey") == null || properties.getProperty("secretKey") == null) {
                throw new IllegalArgumentException("The specified properties data doesn't contain the expected properties 'accessKey' and 'secretKey'.");
            }
            this.f11804a = properties.getProperty("accessKey");
            this.f11805b = properties.getProperty("secretKey");
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (Exception unused2) {
            }
            throw th;
        }
    }
}
