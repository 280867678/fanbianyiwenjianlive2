package com.limit.cache.bean;

import java.util.List;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class SearchLikeWords {
    private List<SearchLikeWordsItem> tags;

    public SearchLikeWords(List<SearchLikeWordsItem> list) {
        this.tags = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchLikeWords copy$default(SearchLikeWords searchLikeWords, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = searchLikeWords.tags;
        }
        return searchLikeWords.copy(list);
    }

    public final List<SearchLikeWordsItem> component1() {
        return this.tags;
    }

    public final SearchLikeWords copy(List<SearchLikeWordsItem> list) {
        return new SearchLikeWords(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchLikeWords) && C7603l.m1984a(this.tags, ((SearchLikeWords) obj).tags);
    }

    public final List<SearchLikeWordsItem> getTags() {
        return this.tags;
    }

    public int hashCode() {
        List<SearchLikeWordsItem> list = this.tags;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setTags(List<SearchLikeWordsItem> list) {
        this.tags = list;
    }

    public String toString() {
        return "SearchLikeWords(tags=" + this.tags + ')';
    }
}
