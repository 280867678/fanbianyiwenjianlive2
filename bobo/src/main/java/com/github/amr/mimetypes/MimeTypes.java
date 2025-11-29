package com.github.amr.mimetypes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class MimeTypes {
    private static MimeTypes singleton;
    private static final Object singletonMonitor = new Object();
    private final Map<String, MimeType> extensions = new HashMap();
    private final Map<String, MimeType> mimeTypes = new HashMap();

    public MimeTypes() {
        load(getDefaultMimeTypesDefinition());
    }

    public static InputStream getDefaultMimeTypesDefinition() {
        InputStream resourceAsStream = MimeTypes.class.getClassLoader().getResourceAsStream("mime.types");
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        throw new IllegalStateException("Could not find the built-in mime.types definition file");
    }

    public static MimeTypes getInstance() {
        if (singleton == null) {
            synchronized (singletonMonitor) {
                if (singleton == null) {
                    singleton = new MimeTypes();
                }
            }
        }
        return singleton;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        r2 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001d, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0021, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0022, code lost:
        r3 = r2;
        r2 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0034, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0038, code lost:
        if (r6 != null) goto L_0x003a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x003e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x003f, code lost:
        r6.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0043, code lost:
        r0.close();
     */
    public MimeTypes load(InputStream inputStream) {
        Throwable th;
        Throwable th2;
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    loadOne(readLine);
                } else {
                    bufferedReader.close();
                    inputStreamReader.close();
                    return this;
                }
            }
            throw th2;
            if (th != null) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
            } else {
                bufferedReader.close();
            }
            throw th2;
            throw th;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public MimeTypes loadOne(String str) {
        if (!str.trim().isEmpty() && !str.startsWith("#")) {
            String[] split = str.toLowerCase().split("\\s", 2);
            if (split.length >= 2) {
                register(new MimeType(split[0], split[1].trim().split("\\s")));
            } else if (split.length == 1) {
                register(new MimeType(split[0], new String[0]));
            }
        }
        return this;
    }

    public MimeTypes register(MimeType mimeType) {
        this.mimeTypes.put(mimeType.getMimeType(), mimeType);
        for (String str : mimeType.getExtensions()) {
            this.extensions.put(str, mimeType);
        }
        return this;
    }

    public MimeType getByExtension(String str) {
        return this.extensions.get(str);
    }
}
