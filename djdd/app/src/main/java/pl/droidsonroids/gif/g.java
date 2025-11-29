package pl.droidsonroids.gif;

import a.b.a.g0;
import java.util.Locale;

/* compiled from: GifError.java */
/* loaded from: classes.dex */
public enum g {
    NO_ERROR(0, "No error"),
    OPEN_FAILED(101, "Failed to open given input"),
    READ_FAILED(102, "Failed to read from given input"),
    NOT_GIF_FILE(103, "Data is not in GIF format"),
    NO_SCRN_DSCR(104, "No screen descriptor detected"),
    NO_IMAG_DSCR(105, "No image descriptor detected"),
    NO_COLOR_MAP(106, "Neither global nor local color map found"),
    WRONG_RECORD(107, "Wrong record type detected"),
    DATA_TOO_BIG(108, "Number of pixels bigger than width * height"),
    NOT_ENOUGH_MEM(109, "Failed to allocate required memory"),
    CLOSE_FAILED(110, "Failed to close given input"),
    NOT_READABLE(111, "Given file was not opened for read"),
    IMAGE_DEFECT(112, "Image is defective, decoding aborted"),
    EOF_TOO_SOON(113, "Image EOF detected before image complete"),
    NO_FRAMES(1000, "No frames found, at least one frame required"),
    INVALID_SCR_DIMS(com.duoduo.util.g.REPORT_POLITICS_ID, "Invalid screen size, dimensions must be positive"),
    INVALID_IMG_DIMS(com.duoduo.util.g.REPORT_ILLEGAL_ID, "Invalid image size, dimensions must be positive"),
    IMG_NOT_CONFINED(com.duoduo.util.g.REPORT_ABUSE_ID, "Image size exceeds screen size"),
    REWIND_FAILED(1004, "Input source rewind failed, animation stopped"),
    INVALID_BYTE_BUFFER(1005, "Invalid and/or indirect byte buffer specified"),
    UNKNOWN(-1, "Unknown error");
    
    @g0

    /* renamed from: a  reason: collision with root package name */
    public final String f13192a;

    /* renamed from: b  reason: collision with root package name */
    int f13193b;

    g(int i2, @g0 String str) {
        this.f13193b = i2;
        this.f13192a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g a(int i2) {
        g[] values;
        for (g gVar : values()) {
            if (gVar.f13193b == i2) {
                return gVar;
            }
        }
        g gVar2 = UNKNOWN;
        gVar2.f13193b = i2;
        return gVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        return String.format(Locale.ENGLISH, "GifError %d: %s", Integer.valueOf(this.f13193b), this.f13192a);
    }

    public int a() {
        return this.f13193b;
    }
}
