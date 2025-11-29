package d.e.b.j.d;

import android.net.Uri;
import com.duoduo.data.model.Video;
import com.duoduo.util.i;
import com.duoduo.util.p;
import com.duoduo.util.v0.a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* compiled from: HttpCacheFilterImpl.java */
/* loaded from: classes.dex */
public class b implements d {
    private static final String m = "HttpCacheFilterImpl";

    /* renamed from: a  reason: collision with root package name */
    private c f8131a;

    /* renamed from: b  reason: collision with root package name */
    private Video f8132b = null;

    /* renamed from: c  reason: collision with root package name */
    private String f8133c = "MP4";

    /* renamed from: d  reason: collision with root package name */
    private String f8134d = null;

    /* renamed from: f  reason: collision with root package name */
    private File f8136f = null;

    /* renamed from: g  reason: collision with root package name */
    private RandomAccessFile f8137g = null;

    /* renamed from: h  reason: collision with root package name */
    private FileChannel f8138h = null;

    /* renamed from: i  reason: collision with root package name */
    private a f8139i = null;

    /* renamed from: j  reason: collision with root package name */
    private boolean f8140j = false;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8141k = false;
    private boolean l = false;

    /* renamed from: e  reason: collision with root package name */
    private String f8135e = i.a(19);

    public b(c cVar) {
        this.f8131a = cVar;
    }

    private int a(long j2, long j3) {
        return (int) (((((float) j2) * 1.0f) / ((float) j3)) * 1.0f * 100.0f);
    }

    private String b(Video video, String str) {
        return video.f3577a + "-" + video.f3583g;
    }

    @Override // d.e.b.j.d.d
    public synchronized void a(Video video, byte[] bArr, long j2, long j3) {
        if (this.l) {
            a.a(m, "createCacheFile-failed->but userBreakCacheFile is true");
            return;
        }
        if (this.f8137g != null) {
            a.a(m, "createCacheFile--->has unfinish file--->save old file");
            a(video);
        }
        boolean z = true;
        if (video == null || video != this.f8132b) {
            StringBuilder sb = new StringBuilder();
            sb.append("createCacheFile--->mv=");
            sb.append(video);
            sb.append("--->is curMv:");
            if (video != this.f8132b) {
                z = false;
            }
            sb.append(z);
            a.a(m, sb.toString());
        } else {
            this.f8136f = new File(this.f8135e + this.f8134d + d.EXT_UNFINISH);
            a.a(m, "cache file path:" + this.f8135e + this.f8134d + d.EXT_UNFINISH);
            try {
                a.a(m, "is cacheing file exist:" + this.f8136f.exists());
                if (j3 > this.f8136f.length()) {
                    a.a(m, "beginpos:" + j3 + ",filesize:" + this.f8136f.length() + ", so just return, do not append data");
                    return;
                }
                a.a(m, "set write file pointer to beginPos:" + j3);
                this.f8137g = new RandomAccessFile(this.f8136f, "rw");
                this.f8138h = this.f8137g.getChannel();
                if (bArr != null) {
                    this.f8138h.position(j3);
                    this.f8141k = true;
                    this.f8138h.write(ByteBuffer.wrap(bArr));
                    a.a(m, "createCacheFile--->firstdata--->" + bArr.length);
                }
                if (this.f8131a != null) {
                    if (this.f8139i == null) {
                        this.f8139i = new a();
                    }
                    this.f8139i.f8128c = this.f8136f.getAbsolutePath();
                    this.f8139i.f8126a = this.f8132b.f3577a;
                    this.f8139i.f8129d = bArr != null ? bArr.length : 0L;
                    this.f8139i.f8130e = j2;
                    this.f8139i.f8127b = this.f8133c;
                    this.f8131a.b(this.f8139i);
                }
            } catch (Exception e2) {
                a.a(m, "createCacheFile --------e2-----IOException-----");
                this.f8140j = true;
                if (this.f8131a != null) {
                    if (this.f8139i == null) {
                        this.f8139i = new a();
                    }
                    this.f8139i.f8126a = this.f8132b.f3577a;
                    this.f8139i.f8127b = this.f8133c;
                    this.f8131a.a(this.f8139i, e2);
                }
                this.f8137g = null;
                try {
                    if (this.f8136f != null) {
                        this.f8136f.delete();
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                this.f8136f = null;
            }
        }
    }

    @Override // d.e.b.j.d.d
    public synchronized File c(Video video) {
        if (video != null) {
            if (video == this.f8132b && this.f8134d != null) {
                File file = new File(this.f8135e + this.f8134d + d.EXT_UNFINISH);
                if (file.exists()) {
                    return file;
                }
            }
        }
        return null;
    }

    @Override // d.e.b.j.d.d
    public synchronized void d(Video video) {
        boolean z = false;
        if (this.f8140j || !this.f8141k || video == null || video != this.f8132b || this.f8137g == null || this.f8136f == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("----saveFinishCacheFile++failed-----modifyFlag:");
            sb.append(this.f8141k);
            sb.append("-->mv is cur:");
            if (video == this.f8132b) {
                z = true;
            }
            sb.append(z);
            sb.append("--->stream is ");
            sb.append(this.f8137g);
            a.a(m, sb.toString());
        } else {
            try {
                this.f8138h.close();
                this.f8137g.close();
                this.f8137g = null;
                this.f8138h = null;
                this.f8141k = false;
                a.a(m, "saveFinishCacheFile-->save file:" + this.f8136f.length());
                Thread.sleep(0L);
                File file = new File(this.f8135e + this.f8134d + d.EXT_FINISH);
                this.f8136f.renameTo(file);
                a.a(m, "saveFinishCacheFile-->rename file:" + file.getName());
                if (!(this.f8131a == null || this.f8139i == null)) {
                    this.f8139i.f8129d = file.length();
                    this.f8139i.f8130e = file.length();
                    this.f8139i.f8128c = file.getAbsolutePath();
                    this.f8131a.a(this.f8139i);
                }
            } catch (Exception e2) {
                a.a(m, "###e###saveFinishCacheFile##IOException####" + e2.getMessage());
            }
        }
    }

    @Override // d.e.b.j.d.d
    public synchronized Uri e() {
        if (this.f8134d != null) {
            File file = new File(this.f8135e + this.f8134d + d.EXT_UNFINISH);
            if (file.exists()) {
                if (file.length() > 1024) {
                    return Uri.fromFile(file);
                }
                file.delete();
            }
        }
        return null;
    }

    @Override // d.e.b.j.d.d
    public synchronized boolean b(Video video) {
        if (video != null) {
            if (video == this.f8132b && this.f8134d != null) {
                return new File(this.f8135e + this.f8134d + d.EXT_UNFINISH).exists();
            }
        }
        return false;
    }

    @Override // d.e.b.j.d.d
    public synchronized void b() {
        this.f8131a = null;
        a(this.f8132b);
        this.f8132b = null;
    }

    @Override // d.e.b.j.d.d
    public synchronized Uri c() {
        if (this.f8134d != null) {
            File file = new File(this.f8135e + this.f8134d + d.EXT_FINISH);
            if (file.exists()) {
                if (file.length() > 1024) {
                    return Uri.fromFile(file);
                }
                file.delete();
            }
        }
        return null;
    }

    @Override // d.e.b.j.d.d
    public synchronized String d() {
        File file = new File(this.f8135e + this.f8134d + d.EXT_FINISH);
        if (file.exists()) {
            File file2 = new File(i.a(16) + this.f8134d + d.EXT_FINISH);
            if (p.a(file, file2)) {
                file.delete();
                return file2.getAbsolutePath();
            }
        }
        return null;
    }

    @Override // d.e.b.j.d.d
    public synchronized void a(Video video, byte[] bArr, int i2, long j2) {
        if (this.l) {
            a.a(m, "appendCacheToFile-failed->but userBreakCacheFile is true");
            return;
        }
        if (this.f8140j || video == null || video != this.f8132b || this.f8134d == null || this.f8137g == null) {
            a.b(m, "appendCacheToFile-failed--->bCacheFileFailed" + this.f8140j + "--->cacheFileNoExt:" + this.f8134d + "--->curCacheFileStream is " + this.f8137g);
        } else {
            try {
                this.f8141k = true;
                if (j2 > this.f8136f.length()) {
                    a.a(m, "appendCacheToFile-failed->beginpos:" + j2 + ",filelength:" + this.f8136f.length());
                    return;
                }
                this.f8138h.position(j2);
                if (bArr.length == i2) {
                    this.f8138h.write(ByteBuffer.wrap(bArr));
                } else {
                    byte[] bArr2 = new byte[i2];
                    System.arraycopy(bArr, 0, bArr2, 0, i2);
                    this.f8138h.write(ByteBuffer.wrap(bArr2));
                }
                if (this.f8131a != null) {
                    this.f8139i.f8129d = this.f8136f.length();
                    this.f8131a.a(this.f8139i, a(this.f8136f.length(), this.f8139i.f8130e));
                }
            } catch (IOException e2) {
                if (!(this.f8131a == null || this.f8139i == null)) {
                    this.f8139i.f8126a = this.f8132b.f3577a;
                    this.f8139i.f8127b = this.f8133c;
                    this.f8131a.a(this.f8139i, e2);
                }
                a.a(m, "---3-------------------appendCacheToFile:" + e2.getMessage());
                this.f8140j = true;
            }
        }
    }

    @Override // d.e.b.j.d.d
    public synchronized void a(Video video, int i2, long j2) {
        if (this.l) {
            a.a(m, "loadCacheFileToAppend-failed->but userBreakCacheFile is true");
            return;
        }
        if (video != null && video == this.f8132b) {
            this.f8136f = new File(this.f8135e + this.f8134d + d.EXT_UNFINISH);
            if (this.f8136f.exists()) {
                try {
                    this.f8137g = new RandomAccessFile(this.f8136f, "rw");
                    this.f8138h = this.f8137g.getChannel();
                    a.a(m, "loadCacheFileToAppend-->old file size:" + this.f8136f.length());
                    if (this.f8131a != null) {
                        if (this.f8139i == null) {
                            this.f8139i = new a();
                        }
                        this.f8139i.f8128c = this.f8136f.getAbsolutePath();
                        this.f8139i.f8126a = this.f8132b.f3577a;
                        this.f8139i.f8129d = this.f8136f.length();
                        this.f8139i.f8130e = j2;
                        this.f8139i.f8127b = this.f8133c;
                        this.f8131a.a(this.f8139i, this.f8136f.length());
                    }
                } catch (FileNotFoundException e2) {
                    a.a(m, "---3-------------------loadCacheFileToAppend:---ex->" + e2.getMessage());
                    this.f8140j = true;
                    this.f8137g = null;
                    this.f8136f = null;
                }
            } else {
                a.a(m, "---2-------------------loadCacheFileToAppend:--not exists-->" + i2);
            }
        }
    }

    @Override // d.e.b.j.d.d
    public synchronized void a(Video video) {
        boolean z = false;
        if (this.f8140j || !this.f8141k || video == null || video != this.f8132b || this.f8137g == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("++3+saveUnfinishCacheFile++failed++++modifyFlag:");
            sb.append(this.f8141k);
            sb.append("-->mv is cur:");
            if (video == this.f8132b) {
                z = true;
            }
            sb.append(z);
            sb.append("--->stream is ");
            sb.append(this.f8137g);
            a.a(m, sb.toString());
        } else {
            try {
                this.f8138h.close();
                this.f8137g.close();
                this.f8137g = null;
                this.f8138h = null;
                this.f8141k = false;
                a.a(m, "saveUnfinishCacheFile-->save file:" + this.f8136f.length());
                if (this.f8131a != null) {
                    this.f8139i.f8129d = this.f8136f.length();
                    this.f8131a.a(this.f8139i);
                }
                this.f8136f = null;
            } catch (Exception e2) {
                a.a(m, "++e+saveUnfinishCacheFile+++:" + e2.getMessage());
            }
        }
    }

    @Override // d.e.b.j.d.d
    public synchronized void a(Video video, String str) {
        if (this.f8132b != null) {
            a.a(m, "setMvInfo");
            a(this.f8132b);
            this.f8137g = null;
            this.f8136f = null;
            this.f8132b = null;
        }
        this.f8132b = video;
        this.f8133c = str;
        if (this.f8132b != null) {
            this.f8134d = b(this.f8132b, str);
        }
    }

    @Override // d.e.b.j.d.d
    public synchronized void a() {
        this.l = true;
        if (this.f8131a != null) {
            this.f8131a.c(this.f8139i);
        }
        if (this.f8141k) {
            this.f8141k = false;
            a(this.f8132b);
        }
    }

    @Override // d.e.b.j.d.d
    public synchronized void a(boolean z) {
        if (z) {
            this.f8132b = null;
            this.f8137g = null;
            this.f8136f = null;
        }
        this.f8141k = false;
        this.l = false;
        this.f8140j = false;
    }
}
