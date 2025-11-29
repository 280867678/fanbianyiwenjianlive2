package com.tencent.cos.xml.model.tag;

import com.tencent.qcloud.core.util.IOUtils;
import java.util.List;

/* loaded from: classes.dex */
public class ListAllMyBuckets {
    public List<Bucket> buckets;
    public Owner owner;

    public String toString() {
        StringBuilder sb = new StringBuilder("{ListAllMyBuckets:\n");
        Owner owner = this.owner;
        if (owner != null) {
            sb.append(owner.toString());
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        sb.append("Buckets:\n");
        for (Bucket bucket : this.buckets) {
            if (bucket != null) {
                sb.append(bucket.toString());
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        sb.append("}");
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("}");
        return sb.toString();
    }

    /* loaded from: classes.dex */
    public static class Owner {
        public String disPlayName;

        /* renamed from: id */
        public String f18781id;

        public String toString() {
            return "{Owner:\nID:" + this.f18781id + IOUtils.LINE_SEPARATOR_UNIX + "DisPlayName:" + this.disPlayName + IOUtils.LINE_SEPARATOR_UNIX + "}";
        }
    }

    /* loaded from: classes.dex */
    public static class Bucket {
        public String createDate;
        public String location;
        public String name;

        public String toString() {
            return "{Bucket:\nName:" + this.name + IOUtils.LINE_SEPARATOR_UNIX + "Location:" + this.location + IOUtils.LINE_SEPARATOR_UNIX + "CreateDate:" + this.createDate + IOUtils.LINE_SEPARATOR_UNIX + "}";
        }
    }
}
