package jaygoo.library.m3u8downloader.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jaygoo.library.m3u8downloader.p476b.C18690d;

/* loaded from: classes3.dex */
public class M3U8 implements Serializable {
    private String basePath;
    private String dirFilePath;
    private long fileSize;
    private M3U8Key m3U8Key;
    private String m3u8FilePath;
    private long totalTime;
    private List<C18694c> tsList = new ArrayList();

    public String getBasePath() {
        return this.basePath;
    }

    public void setBasePath(String str) {
        this.basePath = str;
    }

    public String getM3u8FilePath() {
        return this.m3u8FilePath;
    }

    public void setM3u8FilePath(String str) {
        this.m3u8FilePath = str;
    }

    public String getDirFilePath() {
        return this.dirFilePath;
    }

    public void setDirFilePath(String str) {
        this.dirFilePath = str;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public String getFormatFileSize() {
        this.fileSize = getFileSize();
        long j = this.fileSize;
        return j == 0 ? "" : C18690d.m14866b(j);
    }

    public void setFileSize(long j) {
        this.fileSize = j;
    }

    public List<C18694c> getTsList() {
        return this.tsList;
    }

    public void setTsList(List<C18694c> list) {
        this.tsList = list;
    }

    public void addTs(C18694c cVar) {
        this.tsList.add(cVar);
    }

    public long getTotalTime() {
        this.totalTime = 0L;
        for (C18694c cVar : this.tsList) {
            this.totalTime += (int) (cVar.m14823b() * 1000.0f);
        }
        return this.totalTime;
    }

    public M3U8Key getM3U8Key() {
        M3U8Key m3U8Key = this.m3U8Key;
        return m3U8Key == null ? new M3U8Key("") : m3U8Key;
    }

    public void setM3U8Key(M3U8Key m3U8Key) {
        this.m3U8Key = m3U8Key;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("basePath: " + this.basePath);
        sb.append("\nm3u8FilePath: " + this.m3u8FilePath);
        sb.append("\ndirFilePath: " + this.dirFilePath);
        sb.append("\nfileSize: " + getFileSize());
        sb.append("\nfileFormatSize: " + C18690d.m14866b(this.fileSize));
        sb.append("\ntotalTime: " + this.totalTime);
        Iterator<C18694c> it2 = this.tsList.iterator();
        while (it2.hasNext()) {
            sb.append("\nts: " + it2.next());
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof M3U8)) {
            return false;
        }
        M3U8 m3u8 = (M3U8) obj;
        String str = this.basePath;
        return str != null && str.equals(m3u8.basePath);
    }
}
