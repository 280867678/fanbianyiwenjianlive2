package com.hex.wanshiwu.v2.nidongde.engine.sebo.model.home;

import com.google.gson.annotations.Expose;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.sebo.model.home.Data */
/* loaded from: classes2.dex */
public class Data {
    @Expose
    public Long chooseClassificationId;
    @Expose
    public List<Classification> classifications;
    @Expose
    public List<Object> expands;
    @Expose
    public List<Movie> movies;

    public Long getChooseClassificationId() {
        return this.chooseClassificationId;
    }

    public List<Classification> getClassifications() {
        return this.classifications;
    }

    public List<Object> getExpands() {
        return this.expands;
    }

    public List<Movie> getMovies() {
        return this.movies;
    }

    public void setChooseClassificationId(Long l) {
        this.chooseClassificationId = l;
    }

    public void setClassifications(List<Classification> list) {
        this.classifications = list;
    }

    public void setExpands(List<Object> list) {
        this.expands = list;
    }

    public void setMovies(List<Movie> list) {
        this.movies = list;
    }
}
