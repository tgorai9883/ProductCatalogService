package org.example.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;
import org.springframework.lang.NonNull;

import java.util.List;

@Getter
@Setter
public class SearchRequestDto {
    @NonNull
    private String query;
    private Integer pageNumber = 0;
    private Integer pageSize = 5;
    List<SortParam> sortParams = List.of();
}
