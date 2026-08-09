package com.molquark.springboottestlearn.common;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ResultTest {

    @Test
    void successCarriesDataWithCode200() {
        Result<String> result = Result.success("Hello, World!");

        assertThat(result.getCode()).isEqualTo(200);
        assertThat(result.getMsg()).isEqualTo("success");
        assertThat(result.getData()).isEqualTo("Hello, World!");
    }

    @Test
    void successWithoutDataHasNullData() {
        Result<Void> result = Result.success();

        assertThat(result.getCode()).isEqualTo(200);
        assertThat(result.getData()).isNull();
    }

    @Test
    void errorCarriesCodeAndMsgWithNullData() {
        Result<Void> result = Result.error(500, "boom");

        assertThat(result.getCode()).isEqualTo(500);
        assertThat(result.getMsg()).isEqualTo("boom");
        assertThat(result.getData()).isNull();
    }
}
