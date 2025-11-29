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

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0022, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0023, code lost:
        r1.addSuppressed(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0026, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0029, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x002e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x002f, code lost:
        r4.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0032, code lost:
        throw r1;
     */
    public MimeTypes load(InputStream inputStream) {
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
