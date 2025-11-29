package com.tencent.cos.xml.model.tag;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class Tagging {
    public TagSet tagSet = new TagSet();

    /* loaded from: classes2.dex */
    public static class TagSet {
        public List<Tag> tags = new LinkedList();

        public void addTag(Tag tag) {
            this.tags.add(tag);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TagSet) {
                TagSet tagSet = (TagSet) obj;
                int size = this.tags.size();
                if (size == tagSet.tags.size()) {
                    int i2 = 0;
                    while (true) {
                        size--;
                        if (size == 0) {
                            return true;
                        }
                        if (!this.tags.get(i2).equals(tagSet.tags.get(i2))) {
                            return false;
                        }
                        i2++;
                    }
                }
            }
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Tagging) {
            return this.tagSet.equals(((Tagging) obj).tagSet);
        }
        return false;
    }

    /* loaded from: classes2.dex */
    public static class Tag {
        public String key;
        public String value;

        public Tag(String str, String str2) {
            this.key = str;
            this.value = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Tag)) {
                return false;
            }
            Tag tag = (Tag) obj;
            return this.key.equals(tag.key) && this.value.equals(tag.value);
        }

        public Tag() {
        }
    }
}
