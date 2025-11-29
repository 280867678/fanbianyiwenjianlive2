package com.lzy.okgo.model;

import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.util.C1705g;
import com.lzy.okgo.p286f.HttpUtils;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.MediaType;

/* loaded from: classes2.dex */
public class HttpParams implements Serializable {
    public static final boolean IS_REPLACE = true;
    private static final long serialVersionUID = 7369819159227055048L;
    public LinkedHashMap<String, List<FileWrapper>> fileParamsMap;
    public LinkedHashMap<String, List<String>> urlParamsMap;
    public static final MediaType MEDIA_TYPE_PLAIN = MediaType.m937b("text/plain;charset=utf-8");
    public static final MediaType MEDIA_TYPE_JSON = MediaType.m937b("application/json;charset=utf-8");
    public static final MediaType MEDIA_TYPE_STREAM = MediaType.m937b("application/octet-stream");

    public HttpParams() {
        m12528a();
    }

    public HttpParams(String str, String str2) {
        m12528a();
        m12527a(str, str2, true);
    }

    public HttpParams(String str, File file) {
        m12528a();
        put(str, file);
    }

    /* renamed from: a */
    private void m12528a() {
        this.urlParamsMap = new LinkedHashMap<>();
        this.fileParamsMap = new LinkedHashMap<>();
    }

    public void put(HttpParams httpParams) {
        if (httpParams != null) {
            LinkedHashMap<String, List<String>> linkedHashMap = httpParams.urlParamsMap;
            if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
                this.urlParamsMap.putAll(httpParams.urlParamsMap);
            }
            LinkedHashMap<String, List<FileWrapper>> linkedHashMap2 = httpParams.fileParamsMap;
            if (linkedHashMap2 != null && !linkedHashMap2.isEmpty()) {
                this.fileParamsMap.putAll(httpParams.fileParamsMap);
            }
        }
    }

    public void put(Map<String, String> map, boolean... zArr) {
        if (!(map == null || map.isEmpty())) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue(), zArr);
            }
        }
    }

    public void put(String str, String str2, boolean... zArr) {
        if (zArr == null || zArr.length <= 0) {
            m12527a(str, str2, true);
        } else {
            m12527a(str, str2, zArr[0]);
        }
    }

    public void put(String str, int i, boolean... zArr) {
        if (zArr == null || zArr.length <= 0) {
            m12527a(str, String.valueOf(i), true);
        } else {
            m12527a(str, String.valueOf(i), zArr[0]);
        }
    }

    public void put(String str, long j, boolean... zArr) {
        if (zArr == null || zArr.length <= 0) {
            m12527a(str, String.valueOf(j), true);
        } else {
            m12527a(str, String.valueOf(j), zArr[0]);
        }
    }

    public void put(String str, float f, boolean... zArr) {
        if (zArr == null || zArr.length <= 0) {
            m12527a(str, String.valueOf(f), true);
        } else {
            m12527a(str, String.valueOf(f), zArr[0]);
        }
    }

    public void put(String str, double d, boolean... zArr) {
        if (zArr == null || zArr.length <= 0) {
            m12527a(str, String.valueOf(d), true);
        } else {
            m12527a(str, String.valueOf(d), zArr[0]);
        }
    }

    public void put(String str, char c, boolean... zArr) {
        if (zArr == null || zArr.length <= 0) {
            m12527a(str, String.valueOf(c), true);
        } else {
            m12527a(str, String.valueOf(c), zArr[0]);
        }
    }

    public void put(String str, boolean z, boolean... zArr) {
        if (zArr == null || zArr.length <= 0) {
            m12527a(str, String.valueOf(z), true);
        } else {
            m12527a(str, String.valueOf(z), zArr[0]);
        }
    }

    /* renamed from: a */
    private void m12527a(String str, String str2, boolean z) {
        if (str != null && str2 != null) {
            List<String> list = this.urlParamsMap.get(str);
            if (list == null) {
                list = new ArrayList<>();
                this.urlParamsMap.put(str, list);
            }
            if (z) {
                list.clear();
            }
            list.add(str2);
        }
    }

    public void putUrlParams(String str, List<String> list) {
        if (!(str == null || list == null || list.isEmpty())) {
            for (String str2 : list) {
                m12527a(str, str2, false);
            }
        }
    }

    public void put(String str, File file) {
        put(str, file, file.getName());
    }

    public void put(String str, File file, String str2) {
        put(str, file, str2, HttpUtils.m12614b(str2));
    }

    public void put(String str, FileWrapper fileWrapper) {
        if (str != null && fileWrapper != null) {
            put(str, fileWrapper.file, fileWrapper.fileName, fileWrapper.contentType);
        }
    }

    public void put(String str, File file, String str2, MediaType xVar) {
        if (str != null) {
            List<FileWrapper> list = this.fileParamsMap.get(str);
            if (list == null) {
                list = new ArrayList<>();
                this.fileParamsMap.put(str, list);
            }
            list.add(new FileWrapper(file, str2, xVar));
        }
    }

    public void putFileParams(String str, List<File> list) {
        if (!(str == null || list == null || list.isEmpty())) {
            for (File file : list) {
                put(str, file);
            }
        }
    }

    public void putFileWrapperParams(String str, List<FileWrapper> list) {
        if (!(str == null || list == null || list.isEmpty())) {
            for (FileWrapper fileWrapper : list) {
                put(str, fileWrapper);
            }
        }
    }

    public void removeUrl(String str) {
        this.urlParamsMap.remove(str);
    }

    public void removeFile(String str) {
        this.fileParamsMap.remove(str);
    }

    public void remove(String str) {
        removeUrl(str);
        removeFile(str);
    }

    public void clear() {
        this.urlParamsMap.clear();
        this.fileParamsMap.clear();
    }

    /* loaded from: classes2.dex */
    public static class FileWrapper implements Serializable {
        private static final long serialVersionUID = -2356139899636767776L;
        public transient MediaType contentType;
        public File file;
        public String fileName;
        public long fileSize;

        public FileWrapper(File file, String str, MediaType xVar) {
            this.file = file;
            this.fileName = str;
            this.contentType = xVar;
            this.fileSize = file.length();
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.contentType.toString());
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            objectInputStream.defaultReadObject();
            this.contentType = MediaType.m937b((String) objectInputStream.readObject());
        }

        public String toString() {
            return "FileWrapper{file=" + this.file + ", fileName=" + this.fileName + ", contentType=" + this.contentType + ", fileSize=" + this.fileSize + C1705g.f11538d;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : this.urlParamsMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(C1685a.f11438b);
            }
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
        }
        for (Map.Entry<String, List<FileWrapper>> entry2 : this.fileParamsMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(C1685a.f11438b);
            }
            sb.append(entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue());
        }
        return sb.toString();
    }
}
