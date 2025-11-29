package p477jc.chatinput.model;

import p477jc.chatinput.model.FileItem;

/* renamed from: jc.chatinput.model.VideoItem */
/* loaded from: classes.dex */
public class VideoItem extends FileItem {
    private long mDuration;

    public VideoItem(String str, String str2, String str3, String str4, long j) {
        super(str, str2, str3, str4);
        this.mDuration = j;
    }

    @Override // p477jc.chatinput.model.FileItem
    public FileItem.Type getType() {
        return FileItem.Type.Video;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public void setDuration(long j) {
        this.mDuration = j;
    }
}
