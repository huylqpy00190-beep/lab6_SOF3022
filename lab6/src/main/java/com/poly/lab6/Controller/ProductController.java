package com.poly.lab6.Controller;

import com.poly.lab6.DAO.ProductDAO;
import com.poly.lab6.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class ProductController {
    @Autowired
    ProductDAO dao;
    @RequestMapping("/product/sort")
    public String sort(Model model, @RequestParam("field") Optional<String> field) {
        // Mặc định sắp xếp giảm dần (DESC) theo 'price' nếu không có tham số field
        String sortField = field.orElse("price");
        Sort sort = Sort.by(Sort.Direction.DESC, sortField);

        model.addAttribute("field", sortField.toUpperCase());
        model.addAttribute("items", dao.findAll(sort));
        return "product/sort";
    }

    @RequestMapping("/product/page")
    public String paginate(Model model, @RequestParam("p") Optional<Integer> p) {
        // p.orElse(0) nghĩa là nếu không có tham số p thì mặc định trang đầu tiên (số 0)
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        Page<Product> page = dao.findAll(pageable);

        model.addAttribute("page", page);
        return "product/page";
    }
}
