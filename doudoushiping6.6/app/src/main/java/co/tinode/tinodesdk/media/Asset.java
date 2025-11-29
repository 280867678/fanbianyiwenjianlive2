package co.tinode.tinodesdk.media;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class Asset extends Media implements Serializable {
    public static final String MIME_TYPE = "application/vnd.tinode.asset";
    public List<Media> parts;

    public int addMedia(Media media) {
        if (this.parts == null) {
            this.parts = new LinkedList();
        }
        this.parts.add(media);
        return this.parts.size();
    }
}
