package org.example.infra.result;

import java.util.List;

public class ListResult<T> extends BaseResult {

    private int total;
    private List<T> datas;

    public ListResult() {}
    public ListResult(int total, List<T> datas) {}

    public int getTotal() {
        return total;
    }
    public ListResult<T> setTotal(int total) {
        this.total = total;
        return this;
    }

    public List<T> getDatas() {
        return datas;
    }

    public ListResult setDatas(List<T> datas) {
        this.datas = datas;
        return this;
    }


}
