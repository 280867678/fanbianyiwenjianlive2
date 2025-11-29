package com.tencent.cos.xml.model.tag;

import com.tencent.qcloud.core.util.IOUtils;
import java.util.List;

/* loaded from: classes2.dex */
public class DeleteResult {
    public List<Deleted> deletedList;
    public List<Error> errorList;

    /* loaded from: classes2.dex */
    public static class Deleted {
        public boolean deleteMarker;
        public String deleteMarkerVersionId;
        public String key;
        public String versionId;

        public String toString() {
            return "{Deleted:\nKey:" + this.key + IOUtils.LINE_SEPARATOR_UNIX + "VersionId:" + this.versionId + IOUtils.LINE_SEPARATOR_UNIX + "DeleteMarker:" + this.deleteMarker + IOUtils.LINE_SEPARATOR_UNIX + "DeleteMarkerVersionId:" + this.deleteMarkerVersionId + IOUtils.LINE_SEPARATOR_UNIX + "}";
        }
    }

    /* loaded from: classes2.dex */
    public static class Error {
        public String code;
        public String key;
        public String message;
        public String versionId;

        public String toString() {
            return "{CosError:\nKey:" + this.key + IOUtils.LINE_SEPARATOR_UNIX + "Code:" + this.code + IOUtils.LINE_SEPARATOR_UNIX + "Message:" + this.message + IOUtils.LINE_SEPARATOR_UNIX + "VersionId:" + this.versionId + IOUtils.LINE_SEPARATOR_UNIX + "}";
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{DeleteResult:\n");
        List<Deleted> list = this.deletedList;
        if (list != null) {
            for (Deleted deleted : list) {
                if (deleted != null) {
                    sb.append(deleted.toString());
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
            }
        }
        List<Error> list2 = this.errorList;
        if (list2 != null) {
            for (Error error : list2) {
                if (error != null) {
                    sb.append(error.toString());
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
