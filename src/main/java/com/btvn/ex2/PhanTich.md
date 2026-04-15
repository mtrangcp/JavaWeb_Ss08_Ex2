 - Sai ở thứ tự tham số 
BindingResult không đứng ngay sau @Valid -> Spring không bind lỗi vào BindingResult
 - Validation fail → Spring ném MethodArgumentNotValidException
  +  Trả về 400 Bad Request
  +  Không chạy tới if(bindingResult.hasErrors())


